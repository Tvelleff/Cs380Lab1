package CS380Lab1;

class Node{
	   int value;
	   Node left, right;
	   
	   public Node(int value){
	      this.value = value;
	      left = null;
	      right = null;
	   }

	}

	class BinarySearchTree{

	   Node root;
	  
	   
	   /*
	   recursive insert method
		
	   */
	   /*
	   inserts a node into the tree
	   */
	   public void insert(int value){
	      //tree is empty
	      if(root == null){
	         root = new Node(value);
	         return;
	      }else{
	         Node current = root;
	         Node parent = null;
	         
	         while(true){
	            parent = current;
	            
	            if(value < current.value){
	               current = current.left;
	               if(current == null){
	                  parent.left = new Node(value);
	                  return;
	               }
	            }else{
	               current = current.right;
	               if(current == null){
	                  parent.right = new Node(value);
	                  return;
	               }
	            }
	           
	         }//closing while
	      
	      }//closing main if-else 
	   }
	   
	   /*
	   pre-order traversal
	   Prints the value of every node preorder
	   * * @param root The starting node for the traversal.
	   */
	   public void preOrderTraversal(Node root){
		//implement in here
		   if(root != null){
		         System.out.print(root.value + " ");
		         preOrderTraversal(root.left);
		         preOrderTraversal(root.right);
		      }
		   
	   }

	   
	   
	   /*
	   in-order traversal
	    Prints the value of every node in the order: Left, Root, Right.
	    * * @param root The starting node for the traversal.
	   */
	   public void inOrderTraversal(Node root){
	      //implement in here
		   if(root != null){
		         inOrderTraversal(root.left);
		         System.out.print(root.value + " ");
		         inOrderTraversal(root.right);
		      }
	   }
	   
	   
	   
	   /*
	   post-order traversal
	   * Prints the value of every node in the order: Left, Right, Root.
	    * * @param root The starting node for the traversal.
	   */
	   public void postOrderTraversal(Node root){
      //implement in here
		   if(root != null){
		         postOrderTraversal(root.left);
		         postOrderTraversal(root.right);
		         System.out.print(root.value + " ");
		      }
	   }
	   
	   
	   
	   /*
	   a method to find the node in the tree
	   with a specific value
	   * * @param root The starting node for the search.
	    * @param key The integer value to search for.
	    * @return true if a node with the key is found, false otherwise.
	   */
	   public boolean find(Node root, int key){
		 //implement in here
		   while(root != null){
		         if(root.value == key){
		            return true;
		         } else if(key < root.value){
		            root = root.left;
		         } else {
		            root = root.right;
		         }
		      }
		      return false;
	   }
	   
	   
	   
	   /*
	   a method to find the node in the tree
	   with a smallest key
	   * * @param root The starting node for the search.
	    * @return The smallest integer value in the tree, or -1 if the tree is empty.
	   */
	   public int getMin(Node root){
      //implement in here
		   if(root == null){
		         return -1;
		      }
		      while(root.left != null){
		         root = root.left;
		      }
		      return root.value;
	   }
	  
	  
	  
	   /*
	   a method to find the node in the tree
	   with a largest key
	   * * @param root The starting node for the search.
	    * @return The largest integer value in the tree, or -1 if the tree is empty.
	   */
	   public int getMax(Node root){
      //implement in here
		   if(root == null){
		         return -1;
		      }
		      while(root.right != null){
		         root = root.right;
		      }
		      return root.value;
	   }
	   
	   
	   
	   /*
	   this method will not compile until getMax
	   is implemented
	   */
	   public Node delete(Node root, int key){
	      
	      if(root == null){
	         return root;
	      }else if(key < root.value){
	         root.left = delete(root.left, key);
	      }else if(key > root.value){
	         root.right = delete(root.right, key);
	      }else{
	         //node has been found
	         if(root.left==null && root.right==null){
	            //case #1: leaf node
	            root = null;
	         }else if(root.right == null){
	            //case #2 : only left child
	            root = root.left;
	         }else if(root.left == null){
	            //case #2 : only right child
	            root = root.right;
	         }else{
	            //case #3 : 2 children
	            root.value = getMax(root.left);
	            root.left = delete(root.left, root.value);
	         }
	      }
	      return root;  
	   }
	   
	   
	   
	}



	public class TreeDemov1{
	   public static void main(String[] args){
	      BinarySearchTree t1  = new BinarySearchTree();
	      t1.insert( 24);
	      t1.insert(80);
	      t1.insert(18);
	      t1.insert(9);
	      t1.insert(90);
	      t1.insert(22);

	            
	      System.out.print("in-order :   ");
	      t1.inOrderTraversal(t1.root);
	      System.out.println();
	           
	      
	   }  
	}