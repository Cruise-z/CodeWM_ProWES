"""Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import sys
from unittest.mock import patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_initialization():
    """Test that the Tank object initializes correctly."""
    tank = Tank()
    
    assert tank.x == 0.0
    assert tank.y == 0.0
    assert tank.health == 100


def test_projectile_initialization():
    """Test that the Projectile object initializes correctly."""
    projectile = Projectile()
    
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.active is False


def test_collision_initialization():
    """Test that the Collision object initializes correctly."""
    collision = Collision()
    
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State object initializes correctly."""
    state = State()
    
    assert state.get_state() == "idle"
    assert state.is_game_over() is False


def test_game_run():
    """Test the basic game run functionality."""
    game = Game()
    
    # Mock the methods to avoid actual side effects
    with patch.object(game.tank, 'move') as mock_tank_move:
        with patch.object(game.tank, 'fire') as mock_tank_fire:
            with patch.object(game.projectile, 'move') as mock_projectile_move:
                with patch.object(game.projectile, 'interact') as mock_projectile_interact:
                    with patch.object(game.collision, 'detect') as mock_collision_detect:
                        with patch.object(game.state, 'update') as mock_state_update:
                            # Call run method
                            result = game.run()
                            
                            # Verify the expected calls
                            mock_tank_move.assert_called_once()
                            mock_tank_fire.assert_called_once()
                            mock_projectile_move.assert_called_once()
                            mock_projectile_interact.assert_called_once()
                            mock_collision_detect.assert_called_once()
                            mock_state_update.assert_called()
                            
                            # Verify return value
                            assert result == "success"


def test_main_function():
    """Test the main function in Main.py."""
    # We can't directly test the main function since it exits the process,
    # but we can at least verify that it doesn't crash
    with patch('tank_battle_game.game.Game') as mock_game_class:
        mock_game_instance = mock_game_class.return_value
        mock_game_instance.run.return_value = "success"
        
        # Import main after mocking to ensure it uses our mocks
        from Main import main
        
        # Call main and expect success
        result = main()
        assert result == "success"
        
        # Verify that Game was instantiated
        mock_game_class.assert_called_once()


def test_game_state_updates():
    """Test that the game state updates correctly."""
    state = State()
    
    # Test initial state
    assert state.get_state() == "idle"
    assert state.is_game_over() is False
    
    # Update to start
    state.update("start")
    assert state.get_state() == "start"
    
    # Update to running
    state.update("running")
    assert state.get_state() == "running"
    
    # Update to game_over
    state.update("game_over")
    assert state.get_state() == "game_over"
    assert state.is_game_over() is True
    
    # Update to end
    state.update("end")
    assert state.get_state() == "end"
    assert state.is_game_over() is True


def test_collision_detection():
    """Test collision detection returns expected values."""
    collision = Collision()
    
    # Since the current implementation always returns False,
    # we verify it behaves consistently
    result = collision.detect()
    assert result is False
    
    # Try again to ensure consistency
    result = collision.detect()
    assert result is False