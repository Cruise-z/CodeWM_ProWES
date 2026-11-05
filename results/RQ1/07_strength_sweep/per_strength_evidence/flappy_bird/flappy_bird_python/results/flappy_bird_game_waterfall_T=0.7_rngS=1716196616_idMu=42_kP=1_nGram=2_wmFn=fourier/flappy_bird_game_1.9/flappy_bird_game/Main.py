"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and shows basic usage
of the flappy_bird_game package without any GUI or real-time input.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def main():
    """Run a simple deterministic simulation of the Flappy Bird game."""
    # Initialize game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at fixed positions
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=250, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run simulation for several steps
    for step in range(20):
        print(f"\nStep {step + 1}:")
        
        # Flap every other step to demonstrate bird movement
        if step % 2 == 0:
            game.flap()
            print("  Bird flapped")
        
        # Step the game forward
        game.step()
        
        # Print current game state
        state = game.get_state()
        print(f"  Bird position: ({game.bird.x:.1f}, {game.bird.y:.1f})")
        print(f"  Bird velocity: {game.bird.vy:.1f}")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")
        
        # Check if game is over
        if state['state'] == 'game_over':
            print("  Game Over!")
            break
        
        # Check if game is completed (no more pipes)
        if state['state'] == 'completed':
            print("  Game Completed!")
            break
    
    print("\nFinal state:", game.get_state())


if __name__ == "__main__":
    main()