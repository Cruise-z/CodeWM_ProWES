"""
Minimal headless demonstration of the Flappy Bird game.
This file provides a simple runtime entrypoint that creates a game,
configures pipes deterministically, and steps through the game logic
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a minimal deterministic demo of the Flappy Bird game."""
    # Create game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes at deterministic positions
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=60, gap_y=250, gap_size=150)
    
    # Run a few steps to show the game progression
    print("Starting game simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Step through the game
    for step in range(20):
        game.step()
        state = game.get_state()
        print(f"Step {step+1}: score={state['score']}, bird_y={state['bird']['y']:.1f}, "
              f"game_state={state['state']}")
        
        if state['state'] == 'game_over':
            print("Game Over!")
            break
    
    # Reset and run again
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Take a flap action
    game.flap()
    game.step()
    state = game.get_state()
    print(f"After flap and step: bird_y={state['bird']['y']:.1f}")


if __name__ == "__main__":
    main()