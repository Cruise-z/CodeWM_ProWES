"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
from unittest.mock import patch

# Import the modules that should be included in the test
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game can be instantiated and run without errors.
    
    This test ensures that the basic runtime wiring works correctly,
    verifying that all components can be imported and instantiated.
    """
    # Test that all classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object has the expected attributes
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Verify that the components are of the correct types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection returns boolean.
    
    This test verifies that the collision detection functionality
    returns a boolean value as expected by the game logic.
    """
    collision = Collision()
    
    # Test that detect() returns a boolean value
    result = collision.detect()
    assert isinstance(result, bool)


def test_core_rule_state_management():
    """
    Test one small core rule: state management operations work correctly.
    
    This test verifies that the state management functionality
    allows for proper score and round manipulation.
    """
    state = State()
    
    # Test initial state
    assert state.get_score() == 0
    assert state.get_round() == 1
    assert state.is_game_over() is False
    assert state.get_winner() is None
    
    # Test setting score
    state.set_score(100)
    assert state.get_score() == 100
    
    # Test setting round
    state.set_round(5)
    assert state.get_round() == 5
    
    # Test setting game over
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Test setting winner
    state.set_winner("Player1")
    assert state.get_winner() == "Player1"


def test_main_function_runs():
    """
    Test that the main function runs without errors.
    
    This test simulates running the main function to ensure
    the basic runtime flow works correctly.
    """
    # Mock the game.run() method to avoid actual execution
    with patch.object(Game, 'run') as mock_run:
        # Import main function
        from Main import main
        
        # Call main function
        result = main()
        
        # Verify the return value
        assert result == "Game started successfully"
        
        # Verify that run was called
        mock_run.assert_called_once()


if __name__ == "__main__":
    # Run the tests when the script is executed directly
    test_runtime_wiring()
    test_core_rule_collision_detection()
    test_core_rule_state_management()
    test_main_function_runs()
    print("All tests passed!")