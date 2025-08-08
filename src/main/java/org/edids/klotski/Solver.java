package org.edids.klotski;

import java.util.*;

public class Solver
{
    /**
     * Restituisce la mossa migliore da fare per una determinata configurazione.
     *
     * @param config la configurazione del gioco
     * @return la mossa migliore da fare
     */
    public static String bestMove(String config)
    {
        String ret = db.get(config);
        if (ret == null)
        {
            findSolutions(config);
            ret = db.get(config);
        }
        return ret;
    }

    /**
     * Trova le soluzioni a partire dalla configurazione data.
     *
     * @param config la configurazione di partenza
     */
    private static void findSolutions(String config)
    {
        SolverBoard startBoard = new SolverBoard(config);
        HashSet<SolverBoard> solutions = new HashSet<SolverBoard>();
        Vector<SolverBoard> fastWin = new Vector<SolverBoard>();
        long startTime = System.currentTimeMillis();
        List<SolverBoard> lastLevel = startBoard.possibleMoves();
        breakSearch:
        {
            while (lastLevel.size() > 0)
            {
                List<SolverBoard> toAdd = new ArrayList<>();
                for (SolverBoard b : lastLevel)
                {
                    if (b.winCondition())
                    {
                        fastWin.add(b);
                        break breakSearch ;
                    }
                    else
                    {
                        List<SolverBoard> pm2 = b.possibleMoves();  //finding all poosible moves
                        for (SolverBoard b2 : pm2)
                        {
                            if (!solutions.contains(b2))
                            {
                                toAdd.add(b2);
                                solutions.add(b2);
                            }
                        }
                    }
                }
                lastLevel = toAdd;
            }
        }
        System.out.println("Elapsed time: "+ (System.currentTimeMillis()-startTime) + " ms");

        for (SolverBoard ppp : fastWin)
        {
            SolverBoard b= ppp;
            while (b!=null)
            {
                SolverBoard prevoius = b;
                b=b.getPrevious();
                if (b!=null)
                    db.put(b.getConfiguration(),prevoius.getMove());
            }
        }
    }

    private static HashMap<String, String> db = new HashMap<>();
}
