"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and shows basic usage
of the flappy_bird_game package without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple deterministic simulation of the Flappy Bird game."""
    # Create game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes at fixed positions
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to demonstrate gameplay
    for step in range(20):
        # Occasionally flap to show bird movement
        if step % 5 == 0:
            game.flap()
        
        game.step()
        state = game.get_state()
        
        print(f"Step {step}: Score={state['score']}, "
              f"State={state['state']}, Bird Y={state['bird']['y']:.1f}")
        
        # Stop if game is over
        if state['state'] == 'game_over':
            print("Game Over!")
            break
    
    # Reset and run again to show determinism
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Run one more step
    game.step()
    print(f"After one step: {game.get_state()}")


if __name__ == "__main__":
    main()