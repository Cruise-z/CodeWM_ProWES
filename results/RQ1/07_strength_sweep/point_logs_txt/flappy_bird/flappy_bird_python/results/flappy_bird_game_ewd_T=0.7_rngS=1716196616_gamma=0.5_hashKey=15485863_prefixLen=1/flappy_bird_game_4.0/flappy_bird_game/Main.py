"""
A minimal headless demonstration of the Flappy Bird game mechanics.
This file serves as the runtime entry point and shows basic usage
of the flappy_bird_game package without any GUI or real-time input.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def main():
    """Run a simple deterministic simulation of the Flappy Bird game."""
    # Create game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=150, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate several steps
    for step in range(20):
        print(f"\nStep {step}:")
        
        # Flap every other step to demonstrate bird movement
        if step % 2 == 0:
            game.flap()
            print("  Bird flapped")
        
        # Advance the game state
        game.step()
        
        # Print current state
        state = game.get_state()
        print(f"  Bird position: ({state['bird']['x']:.1f}, {state['bird']['y']:.1f})")
        print(f"  Bird velocity: {state['bird']['vy']:.1f}")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")
        
        # Stop if game is over
        if state["state"] == "game_over":
            print("  Game Over!")
            break
    
    print("\nFinal game state:")
    final_state = game.get_state()
    print(f"  Final score: {final_state['score']}")
    print(f"  Final state: {final_state['state']}")
    
    # Reset the game and run another simulation
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")


if __name__ == "__main__":
    main()