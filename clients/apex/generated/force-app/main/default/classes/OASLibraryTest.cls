@isTest
private class OASLibraryTest {
    @isTest
    private static void equalsSameInstance() {
        OASLibrary library1 = OASLibrary.getExample();
        OASLibrary library2 = library1;
        OASLibrary library3 = new OASLibrary();
        OASLibrary library4 = library3;

        System.assert(library1.equals(library2));
        System.assert(library2.equals(library1));
        System.assert(library1.equals(library1));
        System.assert(library3.equals(library4));
        System.assert(library4.equals(library3));
        System.assert(library3.equals(library3));
    }

    @isTest
    private static void equalsIdenticalInstance() {
        OASLibrary library1 = OASLibrary.getExample();
        OASLibrary library2 = OASLibrary.getExample();
        OASLibrary library3 = new OASLibrary();
        OASLibrary library4 = new OASLibrary();

        System.assert(library1.equals(library2));
        System.assert(library2.equals(library1));
        System.assert(library3.equals(library4));
        System.assert(library4.equals(library3));
    }

    @isTest
    private static void notEqualsDifferentType() {
        OASLibrary library1 = OASLibrary.getExample();
        OASLibrary library2 = new OASLibrary();

        System.assertEquals(false, library1.equals('foo'));
        System.assertEquals(false, library2.equals('foo'));
    }

    @isTest
    private static void notEqualsNull() {
        OASLibrary library1 = OASLibrary.getExample();
        OASLibrary library2 = new OASLibrary();
        OASLibrary library3;

        System.assertEquals(false, library1.equals(library3));
        System.assertEquals(false, library2.equals(library3));
    }

    @isTest
    private static void consistentHashCodeValue() {
        OASLibrary library1 = OASLibrary.getExample();
        OASLibrary library2 = new OASLibrary();

        System.assertEquals(library1.hashCode(), library1.hashCode());
        System.assertEquals(library2.hashCode(), library2.hashCode());
    }

    @isTest
    private static void equalInstancesHaveSameHashCode() {
        OASLibrary library1 = OASLibrary.getExample();
        OASLibrary library2 = OASLibrary.getExample();
        OASLibrary library3 = new OASLibrary();
        OASLibrary library4 = new OASLibrary();

        System.assert(library1.equals(library2));
        System.assert(library3.equals(library4));
        System.assertEquals(library1.hashCode(), library2.hashCode());
        System.assertEquals(library3.hashCode(), library4.hashCode());
    }

    @isTest
    private static void defaultValuesPopulated() {
        OASLibrary library = new OASLibrary();
        System.assertEquals(new Map<String, oas_any_type_not_mapped>(), library.downloads);
        System.assertEquals(new Map<String, String>(), library.natives);
        System.assertEquals(new Map<String, oas_any_type_not_mapped>(), library.extract);
        System.assertEquals(new List<Map<String, oas_any_type_not_mapped>>(), library.rules);
        System.assertEquals(null, library.name);
    }
}
