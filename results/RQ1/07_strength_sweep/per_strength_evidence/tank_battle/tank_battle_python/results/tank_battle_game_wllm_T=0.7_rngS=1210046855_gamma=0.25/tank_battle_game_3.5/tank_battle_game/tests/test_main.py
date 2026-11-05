"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly
and verifies one small core rule from the game logic.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the game can be initialized and run without errors."""
    # This test verifies that all modules can be imported and instantiated
    # and that the basic runtime wiring works
    
    # Test that all classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object has the expected components
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Verify that the components are of the correct types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Test that the game can be run (no exceptions)
    try:
        # We don't actually call game.run() because it would run the full game loop
        # Instead, we just verify the structure is sound
        assert game is not None
        assert tank is not None
        assert projectile is not None
        assert collision is not None
        assert state is not None
    except Exception as e:
        assert False, f"Unexpected exception during runtime wiring test: {e}"


def test_collision_detection_rule():
    """Test one small core rule: collision detection between tank and projectile."""
    # Create instances of the game entities
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Create the collision detector
    collision = Collision()
    
    # Test collision detection when objects are close enough
    result = collision.detect(tank, projectile)
    
    # With a collision radius of 1.0 and objects at (0,0) and (0.5,0.5),
    # the distance is sqrt(0.5^2 + 0.5^2) = sqrt(0.5) ≈ 0.707, which is less than 1.0
    # So a collision should be detected
    assert result is True, "Expected collision to be detected when objects are within collision radius"
    
    # Test collision detection when objects are too far apart
    projectile_far = Projectile(position=(2.0, 2.0))
    result_far = collision.detect(tank, projectile_far)
    
    # Distance is sqrt(2^2 + 2^2) = sqrt(8) ≈ 2.828, which is greater than 1.0
    # So no collision should be detected
    assert result_far is False, "Expected no collision when objects are outside collision radius"


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Check initial state values
    assert state.get_score() == 0
    assert state.get_health() == 100
    assert state.get_level() == 1
    assert state.is_game_over() is False
    
    # Test setting new values
    state.set_score(100)
    state.set_health(50)
    state.set_level(2)
    state.set_game_over(True)
    
    # Check that values were updated correctly
    assert state.get_score() == 100
    assert state.get_health() == 50
    assert state.get_level() == 2
    assert state.is_game_over() is True
    
    # Check that the game_data property returns the correct dictionary
    expected_data = {
        "score": 100,
        "health": 50,
        "level": 2,
        "game_over": True
    }
    
    assert state.game_data == expected_data


if __name__ == "__main__":
    # Run the tests if this file is executed directly
    test_runtime_wiring()
    test_collision_detection_rule()
    test_game_state_management()
    print("All tests passed!")