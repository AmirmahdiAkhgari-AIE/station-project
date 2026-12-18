

public class IdRigistery {
    private static class Entery {
        int id;
        Entery next;

        Entery(int id, Entery next) {
            this.id = id;
            this.next = next;
        }

    }

    private Entery[] buckets;
    private int count;

    public IdRigistery() {
        buckets = new Entery[16];
        count = 0;

    }

    private int indexFor(int id, int lenght) {
        return id % lenght;
    }

    public boolean contains(int id) {
        Entery e = buckets[indexFor(id, buckets.length)];
        while (e != null) {
            if (e.id == id)
                return true;
            e = e.next;

        }
        return false;
    }

    public boolean add(int id) {
        if (contains(id))
            return false;
        if (count + 1 > buckets.length * 3 / 4) {
            resize();
        }

        int i = indexFor(id, buckets.length);
        buckets[i] = new Entery(id, buckets[i]);
        count++;
        return true;
    }

    private void resize() {
        Entery[] old = buckets;
        buckets = new Entery[old.length * 2];
        for (int i = 0; i < old.length; i++) {
            Entery e = old[i];
            while (e != null) {
                Entery nextEntry = e.next;
                int j = indexFor(e.id, buckets.length);
                e.next = buckets[j];
                buckets[j] = e;
                e = nextEntry;

            }
        }
    }

    public int size() {
        return count;
    }
}
