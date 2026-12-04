@isTest
private class OASOldSnapshotTest {
    @isTest
    private static void equalsSameInstance() {
        OASOldSnapshot oldSnapshot1 = OASOldSnapshot.getExample();
        OASOldSnapshot oldSnapshot2 = oldSnapshot1;
        OASOldSnapshot oldSnapshot3 = new OASOldSnapshot();
        OASOldSnapshot oldSnapshot4 = oldSnapshot3;

        System.assert(oldSnapshot1.equals(oldSnapshot2));
        System.assert(oldSnapshot2.equals(oldSnapshot1));
        System.assert(oldSnapshot1.equals(oldSnapshot1));
        System.assert(oldSnapshot3.equals(oldSnapshot4));
        System.assert(oldSnapshot4.equals(oldSnapshot3));
        System.assert(oldSnapshot3.equals(oldSnapshot3));
    }

    @isTest
    private static void equalsIdenticalInstance() {
        OASOldSnapshot oldSnapshot1 = OASOldSnapshot.getExample();
        OASOldSnapshot oldSnapshot2 = OASOldSnapshot.getExample();
        OASOldSnapshot oldSnapshot3 = new OASOldSnapshot();
        OASOldSnapshot oldSnapshot4 = new OASOldSnapshot();

        System.assert(oldSnapshot1.equals(oldSnapshot2));
        System.assert(oldSnapshot2.equals(oldSnapshot1));
        System.assert(oldSnapshot3.equals(oldSnapshot4));
        System.assert(oldSnapshot4.equals(oldSnapshot3));
    }

    @isTest
    private static void notEqualsDifferentType() {
        OASOldSnapshot oldSnapshot1 = OASOldSnapshot.getExample();
        OASOldSnapshot oldSnapshot2 = new OASOldSnapshot();

        System.assertEquals(false, oldSnapshot1.equals('foo'));
        System.assertEquals(false, oldSnapshot2.equals('foo'));
    }

    @isTest
    private static void notEqualsNull() {
        OASOldSnapshot oldSnapshot1 = OASOldSnapshot.getExample();
        OASOldSnapshot oldSnapshot2 = new OASOldSnapshot();
        OASOldSnapshot oldSnapshot3;

        System.assertEquals(false, oldSnapshot1.equals(oldSnapshot3));
        System.assertEquals(false, oldSnapshot2.equals(oldSnapshot3));
    }

    @isTest
    private static void consistentHashCodeValue() {
        OASOldSnapshot oldSnapshot1 = OASOldSnapshot.getExample();
        OASOldSnapshot oldSnapshot2 = new OASOldSnapshot();

        System.assertEquals(oldSnapshot1.hashCode(), oldSnapshot1.hashCode());
        System.assertEquals(oldSnapshot2.hashCode(), oldSnapshot2.hashCode());
    }

    @isTest
    private static void equalInstancesHaveSameHashCode() {
        OASOldSnapshot oldSnapshot1 = OASOldSnapshot.getExample();
        OASOldSnapshot oldSnapshot2 = OASOldSnapshot.getExample();
        OASOldSnapshot oldSnapshot3 = new OASOldSnapshot();
        OASOldSnapshot oldSnapshot4 = new OASOldSnapshot();

        System.assert(oldSnapshot1.equals(oldSnapshot2));
        System.assert(oldSnapshot3.equals(oldSnapshot4));
        System.assertEquals(oldSnapshot1.hashCode(), oldSnapshot2.hashCode());
        System.assertEquals(oldSnapshot3.hashCode(), oldSnapshot4.hashCode());
    }
}
