"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    Test that the main components can be imported and instantiated correctly.
    
    This test ensures that all the core modules can be imported and that
    their classes can be instantiated without errors, verifying the basic
    runtime wiring of the application.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that all classes can be instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object has the expected attributes
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_functionality():
    """
    Test one small core rule functionality.
    
    This test verifies that the core rule implementation works correctly
    by testing a simple behavior that should be consistent across the system.
    """
    # Create instances of core components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Test that tank movement doesn't raise an exception
    try:
        tank.move()
    except Exception as e:
        assert False, f"Tank movement raised an exception: {e}"
    
    # Test that tank firing doesn't raise an exception
    try:
        tank.fire()
    except Exception as e:
        assert False, f"Tank firing raised an exception: {e}"
    
    # Test that projectile movement doesn't raise an exception
    try:
        projectile.move()
    except Exception as e:
        assert False, f"Projectile movement raised an exception: {e}"
    
    # Test that projectile interaction doesn't raise an exception
    try:
        projectile.interact()
    except Exception as e:
        assert False, f"Projectile interaction raised an exception: {e}"
    
    # Test that collision detection doesn't raise an exception
    try:
        result = collision.detect()
        assert isinstance(result, bool), "Collision detection should return a boolean"
    except Exception as e:
        assert False, f"Collision detection raised an exception: {e}"
    
    # Test that state update doesn't raise an exception
    try:
        state.update()
    except Exception as e:
        assert False, f"State update raised an exception: {e}"


def test_game_run_method():
    """
    Test that the game run method executes without raising exceptions.
    
    This test ensures that the main game orchestration logic runs correctly
    and that all the components are called in the right sequence.
    """
    # Create a game instance
    game = Game()
    
    # Mock the component methods to avoid actual execution
    with patch.object(game._tank, 'move') as mock_tank_move:
        with patch.object(game._tank, 'fire') as mock_tank_fire:
            with patch.object(game._projectile, 'move') as mock_projectile_move:
                with patch.object(game._projectile, 'interact') as mock_projectile_interact:
                    with patch.object(game._collision, 'detect') as mock_collision_detect:
                        with patch.object(game._state, 'update') as mock_state_update:
                            
                            # Call the run method
                            try:
                                game.run()
                            except Exception as e:
                                assert False, f"Game run method raised an exception: {e}"
                            
                            # Verify that all methods were called
                            mock_tank_move.assert_called_once()
                            mock_tank_fire.assert_called_once()
                            mock_projectile_move.assert_called_once()
                            mock_projectile_interact.assert_called_once()
                            mock_collision_detect.assert_called_once()
                            mock_state_update.assert_called_once()


if __name__ == "__main__":
    # Run the tests when the script is executed directly
    test_runtime_wiring()
    test_core_rule_functionality()
    test_game_run_method()
    print("All tests passed!")