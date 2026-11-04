"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
"""

import sys
import os

# Add the project root to the Python path to ensure imports work correctly
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the game components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object contains the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of the correct type
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_collision_rule():
    """Test a small core rule: collision detection between tank and projectile."""
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (5, 5) - within collision threshold
    projectile = Projectile(position=(5.0, 5.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, [projectile])
    
    # Since the distance between (0,0) and (5,5) is sqrt(50) ≈ 7.07,
    # which is less than our threshold of 10.0, a collision should be detected
    assert result is True


def test_state_update_rule():
    """Test a small core rule: game state updates based on health."""
    # Create a state with low health
    state = State()
    state._game_data['health'] = 0
    
    # Update the state
    state.update()
    
    # Verify that game over is set to True when health reaches 0
    assert state._game_data['game_over'] is True
    assert state._game_data['winner'] == 'Enemy'


def test_game_run_method():
    """Test that the game run method executes without error."""
    # Create a game instance
    game = Game()
    
    # Call the run method - this should execute without raising an exception
    try:
        game.run()
        # If we get here without exception, the test passes
        assert True
    except Exception as e:
        # If an exception occurs, fail the test
        assert False, f"Game.run() raised an exception: {e}"


if __name__ == "__main__":
    # Run the tests when the script is executed directly
    test_runtime_wiring()
    test_core_collision_rule()
    test_state_update_rule()
    test_game_run_method()
    print("All tests passed!")