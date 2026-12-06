# PROG2004 Assessment 2 — Theme Park Attraction and Visitor Management System

A Java model of a theme park: the people in it, the attractions they visit, and the
operations the park performs on a single day. There is no user interface — the system is
driven by `AssignmentTwo.main`, which demonstrates each of the eight parts of the task and
prints a trace of everything that happens to the console.

**Author:** Guan Chuxin (25258651)
**Unit:** PROG2004 Object Oriented Programming — Assessment 2

## How to run

```bash
javac -d bin src/*.java
java -cp bin AssignmentTwo
```

The program writes `park_backup.txt` and `park_backup_corrupt.txt` into the working
directory when it runs Part 7.

## Project structure

```
src/
  AssignmentTwo.java   Main program: eight labelled demo sections (Parts 1-8)
  Person.java          Abstract superclass for Staff and Visitor
  Staff.java           Park employee; can operate an attraction and carry out inspections
  Visitor.java         Park guest; ordered by age, compared by id
  Attraction.java      Abstract superclass: waiting line, visit history, operator, cycles
  Ride.java            Attraction that runs only when someone is waiting and it is not closed
  Show.java            Attraction that runs every cycle, even to an empty house
  Inspectable.java     Contract for anything staff can inspect (rides, toilets, ...)
  Toilet.java          Facility that is not an attraction but can still be inspected
  ThemePark.java       Holds all attractions; lookup by id, statistics, save and load
```

## Design decisions

| Decision | Where | Why |
|---|---|---|
| Encapsulation | `Person`, `Attraction` | All fields are private. Age can only be changed through `setAge`, which rejects negative values, so an object can never hold an invalid age. The waiting line and history are exposed only as unmodifiable views. |
| Inheritance | `Person → Staff, Visitor`; `Attraction → Ride, Show` | The shared state (id, name, age / waiting line, history, operator, cycle count) is written once in the parent instead of being duplicated in each subclass. |
| Abstraction | `Attraction` (abstract class), `Inspectable` (interface) | `Attraction` cannot be instantiated and leaves `runCycle()` unimplemented, so each kind of attraction must define its own rule. `Inspectable` gives a shared contract to classes with no common ancestor, such as `Ride` and `Toilet`. |
| Polymorphism | `Ride.runCycle`, `Show.runCycle`; `Staff.performInspection(Inspectable)` | The same call behaves differently depending on the real object, and one inspection method works for any inspectable type. |
| Second constructor | `Staff(id, name, age)`, `Visitor(id, name, age)` | Both roles can be built with a sensible default (position "General Staff", ticket id derived from the visitor id), so a caller who does not need those details does not have to invent them. |
| Persistence | `ThemePark.saveToFile`, `loadFromFile` | A readable, line-based text format: one attraction per header line, followed by `QUEUE` and `HISTORY` sections. A single malformed line is skipped instead of losing the whole file. |
| Concurrency | `AssignmentTwo` Part 8 | Two attractions run their cycles at the same time on a fixed thread pool; the shared total is an `AtomicInteger` so no update is lost. |

## Collections used

| Purpose | Collection | Reason |
|---|---|---|
| Waiting line | `Queue<Visitor>` backed by `LinkedList` | Visitors are served in arrival order (FIFO); `offer` at the tail and `poll` from the head are both constant time. |
| Visit history | `ArrayList<Visitor>` | An ordered sequence that allows duplicates — the same visitor may be served more than once — and is mainly appended to, iterated and sorted. |
| Attraction lookup | `HashMap<String, Attraction>` | Retrieval by attraction id in a single step rather than a linear search. |
| Distinct visitors | `HashSet<Visitor>` | Uniqueness is enforced by `Visitor.equals` / `hashCode` (based on id), so a visitor who attended several attractions is counted once. |
| Shared counter | `AtomicInteger` | Two threads update the same total; `addAndGet` is atomic. |

## Parts

1. Modelling the park's people — staff, visitors, ordering by age
2. Modelling the park's attractions — Ride, Show, Toilet, operator assignment, inspection
3. The waiting line — join, serve next, display in order
4. The visit history — record, search, count, display in three orders
5. Operating an attraction — one cycle, with the run rules for each kind
6. Managing the park — registration, lookup by id, per-attraction and park-wide statistics
7. Backing up and restoring — save to file, load into a fresh park, missing and corrupted files
8. Running the park concurrently — two attractions on a thread pool, shared total