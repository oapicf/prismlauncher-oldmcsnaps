@isTest
private class OASOldSnapshotsManifestTest {
    @isTest
    private static void equalsSameInstance() {
        OASOldSnapshotsManifest oldSnapshotsManifest1 = OASOldSnapshotsManifest.getExample();
        OASOldSnapshotsManifest oldSnapshotsManifest2 = oldSnapshotsManifest1;
        OASOldSnapshotsManifest oldSnapshotsManifest3 = new OASOldSnapshotsManifest();
        OASOldSnapshotsManifest oldSnapshotsManifest4 = oldSnapshotsManifest3;

        System.assert(oldSnapshotsManifest1.equals(oldSnapshotsManifest2));
        System.assert(oldSnapshotsManifest2.equals(oldSnapshotsManifest1));
        System.assert(oldSnapshotsManifest1.equals(oldSnapshotsManifest1));
        System.assert(oldSnapshotsManifest3.equals(oldSnapshotsManifest4));
        System.assert(oldSnapshotsManifest4.equals(oldSnapshotsManifest3));
        System.assert(oldSnapshotsManifest3.equals(oldSnapshotsManifest3));
    }

    @isTest
    private static void equalsIdenticalInstance() {
        OASOldSnapshotsManifest oldSnapshotsManifest1 = OASOldSnapshotsManifest.getExample();
        OASOldSnapshotsManifest oldSnapshotsManifest2 = OASOldSnapshotsManifest.getExample();
        OASOldSnapshotsManifest oldSnapshotsManifest3 = new OASOldSnapshotsManifest();
        OASOldSnapshotsManifest oldSnapshotsManifest4 = new OASOldSnapshotsManifest();

        System.assert(oldSnapshotsManifest1.equals(oldSnapshotsManifest2));
        System.assert(oldSnapshotsManifest2.equals(oldSnapshotsManifest1));
        System.assert(oldSnapshotsManifest3.equals(oldSnapshotsManifest4));
        System.assert(oldSnapshotsManifest4.equals(oldSnapshotsManifest3));
    }

    @isTest
    private static void notEqualsDifferentType() {
        OASOldSnapshotsManifest oldSnapshotsManifest1 = OASOldSnapshotsManifest.getExample();
        OASOldSnapshotsManifest oldSnapshotsManifest2 = new OASOldSnapshotsManifest();

        System.assertEquals(false, oldSnapshotsManifest1.equals('foo'));
        System.assertEquals(false, oldSnapshotsManifest2.equals('foo'));
    }

    @isTest
    private static void notEqualsNull() {
        OASOldSnapshotsManifest oldSnapshotsManifest1 = OASOldSnapshotsManifest.getExample();
        OASOldSnapshotsManifest oldSnapshotsManifest2 = new OASOldSnapshotsManifest();
        OASOldSnapshotsManifest oldSnapshotsManifest3;

        System.assertEquals(false, oldSnapshotsManifest1.equals(oldSnapshotsManifest3));
        System.assertEquals(false, oldSnapshotsManifest2.equals(oldSnapshotsManifest3));
    }

    @isTest
    private static void consistentHashCodeValue() {
        OASOldSnapshotsManifest oldSnapshotsManifest1 = OASOldSnapshotsManifest.getExample();
        OASOldSnapshotsManifest oldSnapshotsManifest2 = new OASOldSnapshotsManifest();

        System.assertEquals(oldSnapshotsManifest1.hashCode(), oldSnapshotsManifest1.hashCode());
        System.assertEquals(oldSnapshotsManifest2.hashCode(), oldSnapshotsManifest2.hashCode());
    }

    @isTest
    private static void equalInstancesHaveSameHashCode() {
        OASOldSnapshotsManifest oldSnapshotsManifest1 = OASOldSnapshotsManifest.getExample();
        OASOldSnapshotsManifest oldSnapshotsManifest2 = OASOldSnapshotsManifest.getExample();
        OASOldSnapshotsManifest oldSnapshotsManifest3 = new OASOldSnapshotsManifest();
        OASOldSnapshotsManifest oldSnapshotsManifest4 = new OASOldSnapshotsManifest();

        System.assert(oldSnapshotsManifest1.equals(oldSnapshotsManifest2));
        System.assert(oldSnapshotsManifest3.equals(oldSnapshotsManifest4));
        System.assertEquals(oldSnapshotsManifest1.hashCode(), oldSnapshotsManifest2.hashCode());
        System.assertEquals(oldSnapshotsManifest3.hashCode(), oldSnapshotsManifest4.hashCode());
    }

    @isTest
    private static void maintainRenamedProperties() {
        OASOldSnapshotsManifest oldSnapshotsManifest = new OASOldSnapshotsManifest();
        Map<String, String> x-property-mappings = oldSnapshotsManifest.getx-property-mappings();
        System.assertEquals('oldSnapshots', x-property-mappings.get('old_snapshots'));
    }

    @isTest
    private static void defaultValuesPopulated() {
        OASOldSnapshotsManifest oldSnapshotsManifest = new OASOldSnapshotsManifest();
        System.assertEquals(new List<OASOldSnapshot>(), oldSnapshotsManifest.oldSnapshots);
    }
}
