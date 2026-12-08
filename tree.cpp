// I WANT TO WRITE CODE FOR A TREE
// #include <iostream>
// using namespace std;

// struct Node
// {
//     int data;
//     Node *left;
//     Node *right;
// };

// Node *createNode(int data)
// {
//     Node *newNode = new Node();
//     newNode->data = data;
//     newNode->left = nullptr;
//     newNode->right = nullptr;
//     return newNode;
// }
// // Function to print the tree in in-order
// void printTree(Node *root)
// {
//     if (root == nullptr)
//     {
//         return;
//     }
//     printTree(root->left);     // Traverse the left subtree USING RECURSION
//     cout << root->data << " "; // Print the data of the current node
//     printTree(root->right);    // Traverse the right subtree USING RECURSION
// }
// // Function to print the tree in pre-order
// void printPreOrder(Node *root)
// {
//     if (root == nullptr)
//     {
//         return;
//     }
//     cout << root->data << " ";  // Print the data of the current node
//     printPreOrder(root->left);  // Traverse the left subtree USING RECURSION
//     printPreOrder(root->right); // Traverse the right subtree USING RECURSION
// }
// // Function to print the tree in post-order
// void printPostOrder(Node *root)
// {
//     if (root == nullptr)
//     {
//         return;
//     }
//     printPostOrder(root->left);  // Traverse the left subtree USING RECURSION
//     printPostOrder(root->right); // Traverse the right subtree USING RECURSION
//     cout << root->data << " ";   // Print the data of the current node
// }
// // function to insert a new node in the tree
// Node *insertNode(Node *root, int data)
// {
//     if (root == nullptr)
//     {
//         return createNode(data);
//     }
//     if (data < root->data)
//     {
//         root->left = insertNode(root->left, data); // Insert in the left subtree USING RECURSION
//     }
//     else
//     {
//         root->right = insertNode(root->right, data); // Insert in the right subtree USING RECURSION
//     }
//     return root;
// }
// // function to delete a node from the tree
// Node *deleteNode(Node *root, int data)
// {
//     if (root == nullptr)
//     {
//         return root;
//     }
//     if (data < root->data)
//     {
//         root->left = deleteNode(root->left, data); // Delete from the left subtree USING RECURSION
//     }
//     else if (data > root->data)
//     {
//         root->right = deleteNode(root->right, data); // Delete from the right subtree USING RECURSION
//     }
//     else
//     {
//         // Node with only one child or no child
//         if (root->left == nullptr)
//         {
//             Node *temp = root->right;
//             delete root;
//             return temp;
//         }
//         else if (root->right == nullptr)
//         {
//             Node *temp = root->left;
//             delete root;
//             return temp;
//         }
//         // Node with two children: Get the inorder successor (smallest in the right subtree)
//         Node *temp = root->right;
//         while (temp && temp->left != nullptr)
//         {
//             temp = temp->left;
//         }
//         // Copy the inorder successor's content to this node
//         root->data = temp->data;
//         // Delete the inorder successor
//         root->right = deleteNode(root->right, temp->data);
//     }
//     return root;
// }

// int main()
// {
//     Node *root = nullptr;
//     root = insertNode(root, 50);
//     insertNode(root, 30);
//     insertNode(root, 20);
//     insertNode(root, 40);
//     insertNode(root, 70);
//     insertNode(root, 60);
//     insertNode(root, 80);

//     cout << "In-order traversal: ";
//     printTree(root);
//     cout << endl;

//     cout << "Pre-order traversal: ";
//     printPreOrder(root);
//     cout << endl;

//     cout << "Post-order traversal: ";
//     printPostOrder(root);
//     cout << endl;

//     // root = deleteNode(root, 20);
//     // cout << "In-order traversal after deleting 20: ";
//     // printTree(root);
//     // cout << endl;

//     // root = deleteNode(root, 30);
//     // cout << "In-order traversal after deleting 30: ";
//     // printTree(root);
//     // cout << endl;

//     // root = deleteNode(root, 50);
//     // cout << "In-order traversal after deleting 50: ";
//     // printTree(root);
//     // cout << endl;

//     return 0;
// }
// implementing tree using loops not recursion.
#include <iostream>
using namespace std;
struct Node
{
    int data;
    Node *left;
    Node *right;
};
Node *root, *temp, *ttemp, *p;
void init()
{
    root = nullptr;
    temp = nullptr;
    ttemp = nullptr;
    p = nullptr;
}
void createroot(int data)
{
    root = new Node();
    root->data = data;
    root->left = nullptr;
    root->right = nullptr;
}
void insert(int data)
{
    temp = new Node();
    temp->data = data;
    temp->left = nullptr;
    temp->right = nullptr;
    ttemp = root;
    while (ttemp != nullptr)
    {
        p = ttemp;
        if (data < ttemp->data)
        {
            ttemp = ttemp->left;
        }
        else
        {
            ttemp = ttemp->right;
        }
    }
    if (data < p->data)
    {
        p->left = temp;
    }
    else
    {
        p->right = temp;
    }
}
void inorder()
{
    temp = root;
    while (temp != nullptr)
    {
        if (temp->left == nullptr)
        {
            cout << temp->data << " ";
            temp = temp->right;
        }
        else
        {
            p = temp->left;
            while (p->right != nullptr && p->right != temp)
            {
                p = p->right;
            }
            if (p->right == nullptr)
            {
                p->right = temp;
                temp = temp->left;
            }
            else
            {
                p->right = nullptr;
                cout << temp->data << " ";
                temp = temp->right;
            }
        }
    }
}
int main()
{
    init();
    createroot(50);
    insert(30);
    insert(20);
    insert(40);
    insert(70);
    insert(60);
    insert(80);

    cout << "In-order traversal: ";
    inorder();
    cout << endl;

    return 0;
}
// i want to implement an expression tree with use of stack and infix,prefix and postfix expression.
#include <iostream>
#include <stack>
#include <string>
using namespace std;
class Node
{
public:
    char data;
    Node *left;
    Node *right;
    Node(char val)
    {
        data = val;
        left = nullptr;
        right = nullptr;
    }
};
