require 'json'
require 'prismlauncher_oldmcsnaps'

SHA1_PATTERN = /\A[0-9a-fA-F]{40}\z/

# The Archive.org version JSON ID must be derived from the basename of the
# manifest entry's url, not from its id (e.g. id 1_2 maps to 1.2.json).
def version_json_id_from_url(url)
  File.basename(url, '.json')
end

# raw.githubusercontent.com serves the manifest JSON as text/plain, which the
# generated client refuses to deserialise, so the raw body is parsed through
# the generated OldSnapshotsManifest model instead.
def get_old_minecraft_snapshots(api_instance)
  body = api_instance.get_old_minecraft_snapshots(debug_return_type: 'String')
  PrismLauncherOldMcSnapsClient::OldSnapshotsManifest.build_from_hash(JSON.parse(body, symbolize_names: true))
end

describe 'PrismLauncherOldMcSnapsClient' do
  let(:api_instance) { PrismLauncherOldMcSnapsClient::DefaultApi.new }

  describe 'test prismlauncher old minecraft snapshots' do
    it 'should get old minecraft snapshots manifest' do
      begin
        manifest = get_old_minecraft_snapshots(api_instance)
        expect(manifest).to be_a(PrismLauncherOldMcSnapsClient::OldSnapshotsManifest)
        expect(manifest.old_snapshots).not_to be_empty
        manifest.old_snapshots.each do |old_snapshot|
          puts "id: #{old_snapshot.id}, url: #{old_snapshot.url}"
          expect(old_snapshot.id).to be_a(String)
          expect(old_snapshot.wiki).to be_a(String)
          expect(old_snapshot.url).to be_a(String)
          expect(old_snapshot.sha1).to match(SHA1_PATTERN)
          expect(old_snapshot.size).to be_a(Integer)
          expect(old_snapshot.jar).to be_a(String)
        end
      rescue PrismLauncherOldMcSnapsClient::ApiError => e
        fail "Error when calling DefaultApi->get_old_minecraft_snapshots: #{e}"
      end
    end

    it 'should get archived minecraft version info' do
      begin
        info = api_instance.get_archived_minecraft_version_info('b1.9-pre3')
        puts "id: #{info.id}, type: #{info.type}"
        expect(info.id).to eq('b1.9-pre3')
        expect(info.type).to eq('snapshot')
        expect(info.release_time).to eq('2011-10-06')
        expect(info.assets).to eq('pre-1.6')
        expect(info.main_class).to eq('net.minecraft.launchwrapper.Launch')
        expect(info.minimum_launcher_version).to eq(4)
        expect(info.asset_index.id).to eq('pre-1.6')
        expect(info.asset_index.sha1).to eq('4759bad2824e419da9db32861fcdc3a274336532')
        expect(info.asset_index.size).to eq(73813)
        expect(info.asset_index.total_size).to eq(49381897)
        expect(info.libraries).not_to be_empty
        info.libraries.each do |library|
          expect(library.name).to be_a(String)
        end
      rescue PrismLauncherOldMcSnapsClient::ApiError => e
        fail "Error when calling DefaultApi->get_archived_minecraft_version_info: #{e}"
      end
    end

    it 'should get archived minecraft version info for a manifest entry' do
      begin
        manifest = get_old_minecraft_snapshots(api_instance)
        old_snapshot = manifest.old_snapshots.first
        version_json_id = version_json_id_from_url(old_snapshot.url)
        puts "manifest id: #{old_snapshot.id}, version JSON id: #{version_json_id}"
        info = api_instance.get_archived_minecraft_version_info(version_json_id)
        expect(info.id).to eq(version_json_id)
        expect(info.main_class).to be_a(String)
      rescue PrismLauncherOldMcSnapsClient::ApiError => e
        fail "Error when calling DefaultApi: #{e}"
      end
    end
  end
end
