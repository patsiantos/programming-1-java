// SynonymHandler

/****************************************************************

SynonymHandler handles information about synonyms for various
words.

The synonym data can be read from a file and handled in various
ways. These data consists of several lines, where each line begins
with a word, and this word is followed with a number of synonyms.

The synonym line for a given word can be obtained. It is possible
to add a synonym line, and to remove the synonym line for a given
word. Also a synonym for a particular word can be added, or
removed. The synonym data can be sorted. Lastly, the data can be
written to a given file.

Author: Fadil Galjic
Completed by: Antreas Patsiantos (the method bodies under "add code here")

****************************************************************/

import java.io.*;    // FileReader, BufferedReader, PrintWriter,
                     // IOException
import java.util.Arrays;

class SynonymHandler
{
    // readSynonymData reads the synonym data from a given file
    // and returns the data as an array
    public static String[] readSynonymData (String synonymFile)
                                         throws IOException
    {
        BufferedReader reader = new BufferedReader(new FileReader(synonymFile));
        int numberOfLines = 0;
        String synonymLine = reader.readLine();
        while (synonymLine != null)
        {
            numberOfLines++;
            synonymLine = reader.readLine();
        }
        reader.close();

        String[] synonymData = new String[numberOfLines];
        reader = new BufferedReader(new FileReader(synonymFile));
        for (int i = 0; i < numberOfLines; i++)
            synonymData[i] = reader.readLine();
        reader.close();

        return synonymData;
    }

    // writeSynonymData writes a given synonym data to a given
    // file
    public static void writeSynonymData (String[] synonymData, String synonymFile) throws IOException
    {
        PrintWriter writer = new PrintWriter(synonymFile);
        for (String synonymLine : synonymData)
            writer.println(synonymLine);
        writer.close();
    }

    // synonymLineIndex accepts synonym data, and returns the
    // index of the synonym line corresponding to a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
    private static int synonymLineIndex (String[] synonymData, String word) throws IllegalArgumentException
    {
        int delimiterIndex = 0;
        String w = "";
        int i = 0;
        boolean wordFound = false;
        while (!wordFound  &&  i < synonymData.length)
        {
            delimiterIndex = synonymData[i].indexOf('|');
            w = synonymData[i].substring(0, delimiterIndex).trim();
            if (w.equalsIgnoreCase(word))
                wordFound = true;
            else
                i++;
        }

        if (!wordFound)
            throw new IllegalArgumentException(
                word + " not present");

        return i;
    }

    // getSynonymLine accepts synonym data, and returns
    // the synonym line corresponding to a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
    public static String getSynonymLine (String[] synonymData,
        String word) throws IllegalArgumentException
    {
        int index = synonymLineIndex(synonymData, word);

        return synonymData[index];
    }

    // addSynonymLine accepts synonym data, and adds a given
    // synonym line to the data.
    public static String[] addSynonymLine (String[] synonymData, String synonymLine)
    {
        String[] synData = new String[synonymData.length + 1];
        for (int i = 0; i < synonymData.length; i++)
            synData[i] = synonymData[i];
        synData[synData.length - 1] = synonymLine;

        return synData;
    }

    // removeSynonymLine accepts synonym data, and removes
    // the synonym line corresponding to a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
    public static String[] removeSynonymLine (String[] synonymData, String word) throws IllegalArgumentException
    {
        // add code here
        String[] synData = new String[synonymData.length - 1];

        int x = synonymLineIndex(synonymData, word);

        for (int i = 0; i < x; i++)
            synData[i] = synonymData[i];

        for (int i = x + 1; i < synonymData.length; i++)
        {
            synData[i - 1] = synonymData[i];
        }

        return synData;
    }

    // getSynonyms returns synonyms in a given synonym line.
    private static String[] getSynonyms (String synonymLine)
    {
        // add code here
        int index = synonymLine.indexOf('|');

        String synonymline = synonymLine.substring(index + 1);

        String[] synonymarray = synonymline.split(",");

        for (int i = 0; i < synonymarray.length; i++)
        {
            synonymarray[i] = synonymarray[i].trim();
        }

        return synonymarray;
    }

    // addSynonym accepts synonym data, and adds a given
    // synonym for a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
    public static void addSynonym (String[] synonymData, String word, String synonym) throws IllegalArgumentException
    {
        // add code here
        synonymData[synonymLineIndex(synonymData, word)] = synonymData[synonymLineIndex(synonymData, word)] + ", " + synonym;
    }

    // removeSynonym accepts synonym data, and removes a given
    // synonym for a given word.
    // If the given word or the given synonym is not present, an
    // exception of the type IllegalArgumentException is thrown.
    // If there is only one synonym for the given word, an
    // exception of the type IllegalStateException is thrown.
    public static void removeSynonym (String[] synonymData, String word, String synonym) throws IllegalArgumentException, IllegalStateException
    {
        // add code here
        String[] afterremoval = new String[getSynonyms(synonymData[synonymLineIndex(synonymData, word)]).length - 1];
        String[] beforeremoval = getSynonyms(synonymData[synonymLineIndex(synonymData, word)]);
        int position = -1;

        if (beforeremoval.length == 1)
        {
            throw new IllegalStateException(word + " has only 1 synonym");
        }

        int place;

        for (place = 0; place < beforeremoval.length; place++)
        {
            if (beforeremoval[place].compareToIgnoreCase(synonym) == 0)
            {
                position = place;
            }
        }

        if (position == -1)
        {
            throw new IllegalArgumentException(synonym + " not present");
        }

        for (int i = 0; i < position; i++)
        {
            afterremoval[i] = beforeremoval[i];
        }

        for (int i = position + 1; i < beforeremoval.length; i++)
        {
            afterremoval[i - 1] = beforeremoval[i];
        }

        synonymData[synonymLineIndex(synonymData, word)] = word + " |";

        for (int i = 0; i < afterremoval.length; i++)
        {
            if (i == 0)
            {
                synonymData[synonymLineIndex(synonymData, word)] = synonymData[synonymLineIndex(synonymData, word)] + " " + afterremoval[i];
            }
            else
            {
                synonymData[synonymLineIndex(synonymData, word)] = synonymData[synonymLineIndex(synonymData, word)] + ", " + afterremoval[i];
            }
        }
    }

    // sortIgnoreCase sorts an array of strings, using
    // the selection sort algorithm
    private static void sortIgnoreCase (String[] strings)
    {
        // add code here
        int min = 0;
        String temp = new String();
        for (int i = 0; i < strings.length - 1; i++)
        {
            min = i;

            for (int j = i; j < strings.length; j++)
            {
                if (strings[j].compareToIgnoreCase(strings[min]) < 0)
                {
                    min = j;
                }
            }

            if (min != i)
            {
                temp = strings[i];
                strings[i] = strings[min];
                strings[min] = temp;
            }
        }
    }

    // sortSynonymLine accepts a synonym line, and sorts
    // the synonyms in this line
    private static String sortSynonymLine (String synonymLine)
    {
        // add code here
        String[] sortedline = getSynonyms(synonymLine);
        sortIgnoreCase(sortedline);
        int index = synonymLine.indexOf("|");
        String returnline = synonymLine.substring(0, index + 1);

        for (int i = 0; i < sortedline.length; i++)
        {
            if (i == 0)
            {
                returnline = returnline + " " + sortedline[i];
            }
            else
                returnline = returnline + ", " + sortedline[i];
        }

        return returnline;
    }

    // sortSynonymData accepts synonym data, and sorts its
    // synonym lines and the synonyms in these lines
    public static void sortSynonymData (String[] synonymData)
    {
        // add code here
        sortIgnoreCase(synonymData);

        for (int i = 0; i < synonymData.length; i++)
        {
            synonymData[i] = sortSynonymLine(synonymData[i]);
        }
    }
}
