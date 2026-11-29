#include <cstdlib>
#include <iostream>
#include <string>

#define ELEMENTS_TO_INSERT 8
#define KEY_PREFIX "List item "

struct Node
{
    Node *prev, *next;
    std::string key;
};

struct LinkedList
{
    Node nil;
};

LinkedList *linkedListFactory()
{
    LinkedList &list = *(new LinkedList);
    list.nil.prev = &list.nil;
    list.nil.next = &list.nil;
    list.nil.key = "";

    return &list;
}

void linkedListClear(LinkedList &list)
{
    Node *node = list.nil.next;
    Node *next = nullptr;

    while (node != &list.nil)
    {
        next = node->next;
        delete node;
        node = next;
    }
}

void wstaw(LinkedList &list, const std::string &value)
{
    Node *node = new Node;

    node->prev = &list.nil;
    node->next = list.nil.next;
    node->key = value;

    list.nil.next->prev = node;
    list.nil.next = node;
}

// n2 - S - n3 - n1 - n2 - S

Node *szukaj(LinkedList &list, const std::string &value)
{
    Node *node = list.nil.next;

    while (node != &list.nil && node->key != value)
    {
        node = node->next;
    }

    return node;
}

Node *usun(LinkedList &list, const std::string &value)
{
    Node *x = szukaj(list, value);
    x->prev->next = x->next;
    x->next->prev = x->prev;

    return x;
}

LinkedList *bezpowtorzen(LinkedList *src)
{
    LinkedList &dst = *linkedListFactory();

    Node *node = src->nil.prev;

    while (node != &src->nil)
    {
        if (szukaj(dst, node->key) == &dst.nil)
        {
            wstaw(dst, node->key);
        }

        node = node->prev;
    }

    return &dst;
}

LinkedList *scal(LinkedList &a, LinkedList &b)
{
    LinkedList &dst = *linkedListFactory();

    a.nil.next->prev = &dst.nil;
    b.nil.prev->next = &dst.nil;
    a.nil.prev->next = b.nil.next;
    b.nil.next->prev = a.nil.prev;
    dst.nil.next = a.nil.next;
    dst.nil.prev = b.nil.prev;

    a.nil.prev = &a.nil;
    a.nil.next = &a.nil;
    b.nil.prev = &b.nil;
    b.nil.next = &b.nil;

    return &dst;
}

void drukuj(LinkedList &list)
{
    Node *node = list.nil.next;
    unsigned int i = 1;

    while (node != &list.nil)
    {
        std::cout << i << ": \t" << node->key << std::endl;
        node = node->next;
        i++;
    }
}

int main()
{
    LinkedList &my_list = *linkedListFactory();

    for (size_t i = 0; i < ELEMENTS_TO_INSERT; i++)
    {
        wstaw(my_list, KEY_PREFIX + std::to_string(i + 1));
    }
    for (size_t i = 0; i < ELEMENTS_TO_INSERT; i += 2)
    {
        wstaw(my_list, KEY_PREFIX + std::to_string(i + 1));
    }

    std::cout << "Utworzona lista:\n";
    drukuj(my_list);

    std::string key_to_delete = KEY_PREFIX + std::to_string(ELEMENTS_TO_INSERT / 3 + 1);
    std::cout << "Klucz node do usuniecia: " << key_to_delete << std::endl;
    Node &usuniety_node = *usun(my_list, key_to_delete);

    if (&usuniety_node != &my_list.nil)
    {
        std::cout << "Usunieto: " << usuniety_node.key << std::endl;
        delete &usuniety_node;
    }
    else
    {
        std::cout << "Brak node o podanym kluczu\n";
    }

    std::cout << "\nNowa lista:\n";
    drukuj(my_list);

    LinkedList &my_list_deduplicated = *bezpowtorzen(&my_list);

    std::cout << "\nPierwotna lista:\n";
    drukuj(my_list);
    std::cout << "Zdeduplikowana lista:\n";
    drukuj(my_list_deduplicated);

    LinkedList &my_list_merged = *scal(my_list, my_list_deduplicated);

    std::cout << "\nPierwotna lista:\n";
    drukuj(my_list);
    std::cout << "Zdeduplikowana lista:\n";
    drukuj(my_list_deduplicated);
    std::cout << "Scalona lista:\n";
    drukuj(my_list_merged);

    linkedListClear(my_list_merged);

    return 0;
}