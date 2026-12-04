var assert = require('assert');
var PrismLauncherOldMcSnaps = require('prismlauncheroldmcsnaps');

const SHA1_PATTERN = /^[0-9a-fA-F]{40}$/;

// The Archive.org version JSON ID must be derived from the basename of the
// manifest entry's url, not from its id (e.g. id 1_2 maps to 1.2.json).
function versionJsonIdFromUrl(url) {
  return url.split('/').pop().replace(/\.json$/, '');
}

// raw.githubusercontent.com serves the manifest JSON as text/plain, which the
// generated client does not parse, so the raw response text is parsed through
// the generated OldSnapshotsManifest model instead.
function getOldMinecraftSnapshots(api, callback) {
  api.getOldMinecraftSnapshots(function(error, data, response) {
    if (error) {
      return callback(error);
    }
    var manifest;
    try {
      manifest = PrismLauncherOldMcSnaps.OldSnapshotsManifest.constructFromObject(JSON.parse(response.text));
    } catch (e) {
      return callback(e);
    }
    callback(null, manifest);
  });
}

describe('prismlauncher old minecraft snapshots', function() {

  this.timeout(30000);

  const api = new PrismLauncherOldMcSnaps.DefaultApi();

  it('should get old minecraft snapshots manifest', function(done) {
    getOldMinecraftSnapshots(api, function(error, data) {
      if (error) {
        done(error);
      } else {
        try {
          const oldSnapshots = data.old_snapshots;
          assert.ok(Array.isArray(oldSnapshots));
          assert.ok(oldSnapshots.length > 0);
          oldSnapshots.forEach(function(oldSnapshot) {
            console.log('id: ' + oldSnapshot.id + ', url: ' + oldSnapshot.url);
            assert.equal(typeof(oldSnapshot.id), 'string');
            assert.equal(typeof(oldSnapshot.wiki), 'string');
            assert.equal(typeof(oldSnapshot.url), 'string');
            assert.ok(SHA1_PATTERN.test(oldSnapshot.sha1));
            assert.equal(typeof(oldSnapshot.size), 'number');
            assert.equal(typeof(oldSnapshot.jar), 'string');
          });
          done();
        } catch (e) {
          done(e);
        }
      }
    });
  });

  it('should get archived minecraft version info', function(done) {
    var callback = function(error, data, response) {
      if (error) {
        done(error);
      } else {
        try {
          console.log('id: ' + data.id + ', type: ' + data.type);
          assert.equal(data.id, 'b1.9-pre3');
          assert.equal(data.type, 'snapshot');
          assert.equal(data.releaseTime, '2011-10-06');
          assert.equal(data.assets, 'pre-1.6');
          assert.equal(data.mainClass, 'net.minecraft.launchwrapper.Launch');
          assert.equal(data.minimumLauncherVersion, 4);
          assert.equal(data.assetIndex.id, 'pre-1.6');
          assert.equal(data.assetIndex.sha1, '4759bad2824e419da9db32861fcdc3a274336532');
          assert.equal(data.assetIndex.size, 73813);
          assert.equal(data.assetIndex.totalSize, 49381897);
          assert.ok(Array.isArray(data.libraries));
          assert.ok(data.libraries.length > 0);
          data.libraries.forEach(function(library) {
            assert.equal(typeof(library.name), 'string');
          });
          done();
        } catch (e) {
          done(e);
        }
      }
    };
    api.getArchivedMinecraftVersionInfo('b1.9-pre3', {}, callback);
  });

  it('should get archived minecraft version info for a manifest entry', function(done) {
    getOldMinecraftSnapshots(api, function(error, manifest) {
      if (error) {
        return done(error);
      }
      const oldSnapshot = manifest.old_snapshots[0];
      const versionJsonId = versionJsonIdFromUrl(oldSnapshot.url);
      console.log('manifest id: ' + oldSnapshot.id + ', version JSON id: ' + versionJsonId);
      api.getArchivedMinecraftVersionInfo(versionJsonId, {}, function(error, data, response) {
        if (error) {
          return done(error);
        }
        try {
          assert.equal(data.id, versionJsonId);
          assert.equal(typeof(data.mainClass), 'string');
          done();
        } catch (e) {
          done(e);
        }
      });
    });
  });

});
