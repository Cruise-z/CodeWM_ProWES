"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and shows basic usage
of the flappy_bird_game package without any GUI or real-time input.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def main():
    """Run a minimal demonstration of the Flappy Bird game."""
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes at fixed positions
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=150, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=250, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to demonstrate the game mechanics
    for step in range(20):
        # Occasionally flap to show bird movement
        if step % 5 == 0:
            game.flap()
        
        game.step()
        state = game.get_state()
        
        print(f"Step {step}: Bird position ({state['bird']['x']:.1f}, {state['bird']['y']:.1f}), "
              f"Score: {state['score']}, State: {state['state']}")
        
        if state['state'] in ('game_over', 'completed'):
            print("Game ended!")
            break
    
    # Reset and run another sequence
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Demonstrate pipe movement by stepping several times
    for step in range(10):
        game.step()
        state = game.get_state()
        print(f"Step {step}: Bird position ({state['bird']['x']:.1f}, {state['bird']['y']:.1f}), "
              f"Score: {state['score']}, State: {state['state']}")


if __name__ == "__main__":
    main()