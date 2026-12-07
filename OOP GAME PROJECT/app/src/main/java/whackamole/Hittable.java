package whackamole;

/** Abstraction: Player only needs to know "this thing can be hit and gives points". */
public interface Hittable {
    int onHit();          // points gained (or lost) when hit
    String getName();
}
