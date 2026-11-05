"""
A minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entrypoint and shows basic game flow
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def main():
    """Run a simple deterministic simulation of the Flappy Bird game."""
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at fixed positions for deterministic behavior
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate a few steps
    for step in range(20):
        # Occasionally make the bird flap
        if step % 7 == 0:
            game.flap()
            
        game.step()
        
        # Print current game state
        state = game.get_state()
        print(f"Step {step}: score={state['score']}, "
              f"bird_y={game.bird.y:.1f}, "
              f"bird_vy={game.bird.vy:.1f}, "
              f"game_state={state['state']}")
        
        # Stop if game is over
        if state["state"] == "game_over":
            print("Game Over!")
            break
            
        # Stop if game is completed
        if state["state"] == "completed":
            print("Game Completed!")
            break
    
    print("Final game state:", game.get_state())


if __name__ == "__main__":
    main()