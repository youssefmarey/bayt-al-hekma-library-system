package org.example;

import org.example.model.LibraryItem;
import org.example.model.Member;

public class Library {
    private static final int MAX_SIZE = 10;
    private final LibraryItem[] items = new LibraryItem[MAX_SIZE];
    private final Member[] members = new Member[MAX_SIZE];
    private int libraryItemCount = 0;
    private int memberCount = 0;

    public LibraryItem findItem(int id) {
        for (int i = 0; i < libraryItemCount; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;

    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Cannot add item: item is null");
            return false;
        }
        if (libraryItemCount >= MAX_SIZE) {
            System.out.println("Cannot add item: library is full");
            return false;
        }
        if (findItem(item.getId()) != null) {
            System.out.println("Cannot add item: an item with this ID already exists");
            return false;
        }

        items[libraryItemCount] = item;
        libraryItemCount++;
        return true;
    }

    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Cannot register member: member is null");
            return false;
        }
        if (memberCount >= MAX_SIZE) {
            System.out.println("Cannot register member: member list is full");
            return false;
        }
        if (findMember(member.getId()) != null) {
            System.out.println("Cannot register member: a member with this ID already exists");
            return false;
        }

        members[memberCount] = member;
        memberCount++;
        return true;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        LibraryItem libraryItem = findItem(itemId);

        if (member == null) {
            System.out.println("Cannot borrow: member not found");
            return false;
        }
        if (libraryItem == null) {
            System.out.println("Cannot borrow: item not found");
            return false;
        }
        if (!libraryItem.isAvailable()) {
            System.out.println("Cannot borrow: item is already borrowed");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println("Cannot borrow: member has reached the borrowing limit");
            return false;
        }
        if (libraryItem.borrowBy(memberId)) {
            member.addBorrowed();
            return true;
        } else {
            System.out.println("Cannot borrow: the item could not be borrowed");
            return false;
        }
    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        Member member = findMember(memberId);
        LibraryItem libraryItem = findItem(itemId);
        if (member == null) {
            System.out.println("Cannot return: member not found");
            return -1;
        }
        if (libraryItem == null) {
            System.out.println("Cannot return: item not found");
            return -1;
        }
        if (daysLate < 0) {
            System.out.println("Cannot return: days late cannot be negative");
            return -1;
        }
        if (libraryItem.getBorrowerId() != memberId) {
            System.out.println("Cannot return: this member does not hold this item");
            return -1;
        }

        double fee = libraryItem.calculateLateFee(daysLate);

        if (libraryItem.returnBy(memberId)) {
            member.removeBorrowed();
            return fee;
        } else {
            System.out.println("Cannot return: the item could not be returned");
            return -1;
        }

    }

    public void displayItems() {
        if (libraryItemCount == 0) {
            System.out.println("No items in the library yet");
        } else {
            for (int i = 0; i < libraryItemCount; i++) {
                System.out.println(items[i].getSummary());
            }
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members registered yet");
        } else {
            for (int i = 0; i < memberCount; i++) {
                System.out.println(members[i].getSummary());
            }
        }
    }

}
