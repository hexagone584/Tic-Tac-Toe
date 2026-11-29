#!/bin/bash
#Auxillary script that is called if the user selects minimax to be Menace's opponent
case "$1" in
    "init")
        StatTable=$2
        printf -- "Trial Number,Who Won,Menace Starting,Number of Turns\n" > "$StatTable"
        echo "Menace vs Minimax"
		javac -d . $(find . -name "MiniMaxBot.java")
        ;;
    "play")
        ActualBoard=$2
        Placement=$3
        player=$4

        while [[ "$minimaxPlacementStatus" !=  "Success" ]]; do
			minimaxPlacement=$(java "MiniMaxBot" "$(cat $ActualBoard)")
			minimaxPlacementStatus=$(java "$Placement" "$minimaxPlacement" "$player" "$ActualBoard")
			if [[ $minimaxPlacementStatus != "Success" ]]; then
				echo "minimax is playing wrong!"
				echo "currentBoard:"
				cat $ActualBoard
				exit 1
			fi
        done
        ;;
esac