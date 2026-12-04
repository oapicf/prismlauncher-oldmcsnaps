@isTest
private class OASAssetIndexTest {
    @isTest
    private static void equalsSameInstance() {
        OASAssetIndex assetIndex1 = OASAssetIndex.getExample();
        OASAssetIndex assetIndex2 = assetIndex1;
        OASAssetIndex assetIndex3 = new OASAssetIndex();
        OASAssetIndex assetIndex4 = assetIndex3;

        System.assert(assetIndex1.equals(assetIndex2));
        System.assert(assetIndex2.equals(assetIndex1));
        System.assert(assetIndex1.equals(assetIndex1));
        System.assert(assetIndex3.equals(assetIndex4));
        System.assert(assetIndex4.equals(assetIndex3));
        System.assert(assetIndex3.equals(assetIndex3));
    }

    @isTest
    private static void equalsIdenticalInstance() {
        OASAssetIndex assetIndex1 = OASAssetIndex.getExample();
        OASAssetIndex assetIndex2 = OASAssetIndex.getExample();
        OASAssetIndex assetIndex3 = new OASAssetIndex();
        OASAssetIndex assetIndex4 = new OASAssetIndex();

        System.assert(assetIndex1.equals(assetIndex2));
        System.assert(assetIndex2.equals(assetIndex1));
        System.assert(assetIndex3.equals(assetIndex4));
        System.assert(assetIndex4.equals(assetIndex3));
    }

    @isTest
    private static void notEqualsDifferentType() {
        OASAssetIndex assetIndex1 = OASAssetIndex.getExample();
        OASAssetIndex assetIndex2 = new OASAssetIndex();

        System.assertEquals(false, assetIndex1.equals('foo'));
        System.assertEquals(false, assetIndex2.equals('foo'));
    }

    @isTest
    private static void notEqualsNull() {
        OASAssetIndex assetIndex1 = OASAssetIndex.getExample();
        OASAssetIndex assetIndex2 = new OASAssetIndex();
        OASAssetIndex assetIndex3;

        System.assertEquals(false, assetIndex1.equals(assetIndex3));
        System.assertEquals(false, assetIndex2.equals(assetIndex3));
    }

    @isTest
    private static void consistentHashCodeValue() {
        OASAssetIndex assetIndex1 = OASAssetIndex.getExample();
        OASAssetIndex assetIndex2 = new OASAssetIndex();

        System.assertEquals(assetIndex1.hashCode(), assetIndex1.hashCode());
        System.assertEquals(assetIndex2.hashCode(), assetIndex2.hashCode());
    }

    @isTest
    private static void equalInstancesHaveSameHashCode() {
        OASAssetIndex assetIndex1 = OASAssetIndex.getExample();
        OASAssetIndex assetIndex2 = OASAssetIndex.getExample();
        OASAssetIndex assetIndex3 = new OASAssetIndex();
        OASAssetIndex assetIndex4 = new OASAssetIndex();

        System.assert(assetIndex1.equals(assetIndex2));
        System.assert(assetIndex3.equals(assetIndex4));
        System.assertEquals(assetIndex1.hashCode(), assetIndex2.hashCode());
        System.assertEquals(assetIndex3.hashCode(), assetIndex4.hashCode());
    }
}
