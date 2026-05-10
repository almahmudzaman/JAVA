/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basicjava;
public class BookShop {
  String name;
  TextBook textBooks[];
  StoryBook storyBooks[];
  int textBookCount;
  int storyBookCount;

  BookShop() {
    name = "";
    textBooks = new TextBook[100];
    storyBooks = new StoryBook[100];
    textBookCount = 0;
    storyBookCount = 0;
  }

  BookShop(String name) {
    this.name = name;
    textBooks = new TextBook[100];
    storyBooks = new StoryBook[100];
    textBookCount = 0;
    storyBookCount = 0;
  }

  void setName(String name) {
    this.name = name;
  }

  String getName() {
    return name;
  }

  boolean insertTextBook(TextBook tb) {
    if (textBookCount < 100) {
      textBooks[textBookCount] = tb;
      textBookCount++;
      return true;
    } else {
      return false;
    }
  }

  boolean removeTextBook(TextBook tb) {
    for (int i = 0; i < textBookCount; i++) {
      if (textBooks[i].equals(tb)) {
        for (int j = i; j < textBookCount - 1; j++) {
          textBooks[j] = textBooks[j + 1];
        }
        textBookCount--;
        return true;
      }
    }
    return false;
  }

  TextBook searchTextBook(String isbn) {
    for (int i = 0; i < textBookCount; i++) {
      if (textBooks[i].getIsbn().equals(isbn)) 
		{
			return textBooks[i];
		}

    }
    return null;
  }

  void showAllTextBooks() {
    for (int i = 0; i < textBookCount; i++) {
      textBooks[i].showInfo();
    }
  }

  boolean insertStoryBook(StoryBook sb) {
    if (storyBookCount < 100) {
      storyBooks[storyBookCount] = sb;
      storyBookCount++;
      return true;
    } else {
      return false;
    }
  }

  boolean removeStoryBook(StoryBook sb) {
    for (int i = 0; i < storyBookCount; i++) {
      if (storyBooks[i].equals(sb)) {
        for (int j = i; j < storyBookCount - 1; j++) {
          storyBooks[j] = storyBooks[j + 1];
        }
        storyBookCount--;
        return true;
      }
    }
    return false;
  }

  StoryBook searchStoryBook(String isbn) {
    for (int i = 0; i < storyBookCount; i++) {
      if (storyBooks[i].setIsbn().equals(isbn)) {
        return storyBooks[i];
      }
    }
    return null;
  }

  void showAllStoryBooks() {
    for (int i = 0; i < storyBookCount; i++) {
      storyBooks[i].showInfo();
    }
  }
}

