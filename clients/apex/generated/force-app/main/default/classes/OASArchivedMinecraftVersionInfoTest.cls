@isTest
private class OASArchivedMinecraftVersionInfoTest {
    @isTest
    private static void equalsSameInstance() {
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo1 = OASArchivedMinecraftVersionInfo.getExample();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo2 = archivedMinecraftVersionInfo1;
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo3 = new OASArchivedMinecraftVersionInfo();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo4 = archivedMinecraftVersionInfo3;

        System.assert(archivedMinecraftVersionInfo1.equals(archivedMinecraftVersionInfo2));
        System.assert(archivedMinecraftVersionInfo2.equals(archivedMinecraftVersionInfo1));
        System.assert(archivedMinecraftVersionInfo1.equals(archivedMinecraftVersionInfo1));
        System.assert(archivedMinecraftVersionInfo3.equals(archivedMinecraftVersionInfo4));
        System.assert(archivedMinecraftVersionInfo4.equals(archivedMinecraftVersionInfo3));
        System.assert(archivedMinecraftVersionInfo3.equals(archivedMinecraftVersionInfo3));
    }

    @isTest
    private static void equalsIdenticalInstance() {
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo1 = OASArchivedMinecraftVersionInfo.getExample();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo2 = OASArchivedMinecraftVersionInfo.getExample();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo3 = new OASArchivedMinecraftVersionInfo();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo4 = new OASArchivedMinecraftVersionInfo();

        System.assert(archivedMinecraftVersionInfo1.equals(archivedMinecraftVersionInfo2));
        System.assert(archivedMinecraftVersionInfo2.equals(archivedMinecraftVersionInfo1));
        System.assert(archivedMinecraftVersionInfo3.equals(archivedMinecraftVersionInfo4));
        System.assert(archivedMinecraftVersionInfo4.equals(archivedMinecraftVersionInfo3));
    }

    @isTest
    private static void notEqualsDifferentType() {
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo1 = OASArchivedMinecraftVersionInfo.getExample();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo2 = new OASArchivedMinecraftVersionInfo();

        System.assertEquals(false, archivedMinecraftVersionInfo1.equals('foo'));
        System.assertEquals(false, archivedMinecraftVersionInfo2.equals('foo'));
    }

    @isTest
    private static void notEqualsNull() {
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo1 = OASArchivedMinecraftVersionInfo.getExample();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo2 = new OASArchivedMinecraftVersionInfo();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo3;

        System.assertEquals(false, archivedMinecraftVersionInfo1.equals(archivedMinecraftVersionInfo3));
        System.assertEquals(false, archivedMinecraftVersionInfo2.equals(archivedMinecraftVersionInfo3));
    }

    @isTest
    private static void consistentHashCodeValue() {
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo1 = OASArchivedMinecraftVersionInfo.getExample();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo2 = new OASArchivedMinecraftVersionInfo();

        System.assertEquals(archivedMinecraftVersionInfo1.hashCode(), archivedMinecraftVersionInfo1.hashCode());
        System.assertEquals(archivedMinecraftVersionInfo2.hashCode(), archivedMinecraftVersionInfo2.hashCode());
    }

    @isTest
    private static void equalInstancesHaveSameHashCode() {
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo1 = OASArchivedMinecraftVersionInfo.getExample();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo2 = OASArchivedMinecraftVersionInfo.getExample();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo3 = new OASArchivedMinecraftVersionInfo();
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo4 = new OASArchivedMinecraftVersionInfo();

        System.assert(archivedMinecraftVersionInfo1.equals(archivedMinecraftVersionInfo2));
        System.assert(archivedMinecraftVersionInfo3.equals(archivedMinecraftVersionInfo4));
        System.assertEquals(archivedMinecraftVersionInfo1.hashCode(), archivedMinecraftVersionInfo2.hashCode());
        System.assertEquals(archivedMinecraftVersionInfo3.hashCode(), archivedMinecraftVersionInfo4.hashCode());
    }

    @isTest
    private static void maintainRenamedProperties() {
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo = new OASArchivedMinecraftVersionInfo();
        Map<String, String> x-property-mappings = archivedMinecraftVersionInfo.getx-property-mappings();
        System.assertEquals('r_time', x-property-mappings.get('time'));
    }

    @isTest
    private static void defaultValuesPopulated() {
        OASArchivedMinecraftVersionInfo archivedMinecraftVersionInfo = new OASArchivedMinecraftVersionInfo();
        System.assertEquals(new List<OASLibrary>(), archivedMinecraftVersionInfo.libraries);
        System.assertEquals(null, archivedMinecraftVersionInfo.id);
        System.assertEquals(null, archivedMinecraftVersionInfo.type);
        System.assertEquals(null, archivedMinecraftVersionInfo.r_time);
        System.assertEquals(null, archivedMinecraftVersionInfo.releaseTime);
        System.assertEquals(null, archivedMinecraftVersionInfo.assets);
        System.assertEquals(null, archivedMinecraftVersionInfo.assetIndex);
        System.assertEquals(null, archivedMinecraftVersionInfo.mainClass);
        System.assertEquals(null, archivedMinecraftVersionInfo.minecraftArguments);
        System.assertEquals(null, archivedMinecraftVersionInfo.minimumLauncherVersion);
    }
}
