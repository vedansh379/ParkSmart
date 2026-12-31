# Presenting ParkSmart

## How the modules interact

    Attendant
        |
        v
    Main.java  (menu and Scanner)
        |
        +-- 1 or 2 --> ParkingLot.processVehicle()
        |                  |
        |                  +-- Validate input and call find()
        |                  +-- Entry: reject duplicate or call park()
        |                  +-- Exit: clear matching slot or report missing car
        |                  +-- Return a message to Main
        |
        +-- 3 ------> ParkingLot.showSlots()
        +-- 4 ------> End session
        |
        v
    ParkingLot.showSummary() and repeat menu

Main reads input. ParkingLot owns the array and counter. Only successful
entries and departures change the counter. Its value always equals the
number of non-null array elements.

## Live demo

| Action | Expected result | Occupancy |
|---|---|---|
| Start | 10 free spaces | 0% |
| Park A1, then B2 | Slots 1 and 2 occupied | 20% |
| Park a1 | Duplicate rejected | 20% |
| Remove A1 | Slot 1 free | 10% |
| Park C3 | Slot 1 reused | 20% |
| Show slots | C3 in slot 1, B2 in slot 2 | 20% |
| Remove Z9 | Vehicle not found | 20% |

To demonstrate a full lot, park eight more cars with distinct numbers.
Try one extra car. It should be rejected and occupancy should stay at 100%.

## Questions you may get

**Why an array?** The number of spaces is fixed. Index 0 represents slot 1.
A null element means the space is free. Clearing it keeps other cars in place.

**Why does entry take O(n) time?** With n spaces, checking for a duplicate
and finding a free space take at most two scans. The work grows linearly.
Removing a car and listing spaces also take O(n) time. The array uses O(n) space.

**How is occupancy calculated?** Divide occupied spaces by capacity and
multiply by 100. For two cars, 100.0 x 2 / 10 gives 20%. The counter lets
the program report this in O(1) time without scanning the array.

**What happens after closing the program?** Records disappear. Saving the
array to a file would allow the next session to restore the parking lot.
