"""Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and one small core rule
are functioning correctly according to the protocol specification.
"""

import sys
from unittest.mock import patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game object can be initialized successfully."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank.x == initial_x + 1.0
    assert tank.y == initial_y + 1.0


def test_projectile_movement():
    """Test that the Projectile can move when active."""
    projectile = Projectile()
    
    # Initially inactive
    assert not projectile.active
    
    # Activate projectile
    projectile.active = True
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile.x == initial_x + 2.0
    assert projectile.y == initial_y + 2.0


def test_collision_detection():
    """Test that Collision can detect collisions between tank and projectile."""
    collision = Collision()
    
    # Test case where collision occurs (distance <= 1.0)
    tank_pos = (0.0, 0.0)
    projectile_pos = (0.5, 0.5)
    assert collision.detect(tank_pos, projectile_pos) is True
    
    # Test case where no collision occurs (distance > 1.0)
    tank_pos = (0.0, 0.0)
    projectile_pos = (2.0, 2.0)
    assert collision.detect(tank_pos, projectile_pos) is False


def test_game_state_management():
    """Test that State can manage game states correctly."""
    state = State()
    
    # Test initial state
    assert state.get_current_state() == "idle"
    assert state.is_game_over() is False
    
    # Test updating state
    state.update("start")
    assert state.get_current_state() == "start"
    
    # Test game over state
    state.update("game_over")
    assert state.is_game_over() is True
    assert state.get_current_state() == "game_over"


def test_game_run():
    """Test that the Game can run successfully."""
    game = Game()
    
    # Mock the methods to avoid actual game logic
    with patch.object(game.tank, 'move') as mock_tank_move, \
         patch.object(game.tank, 'fire') as mock_tank_fire, \
         patch.object(game.projectile, 'move') as mock_proj_move, \
         patch.object(game.projectile, 'interact') as mock_proj_interact, \
         patch.object(game.collision, 'detect') as mock_collision_detect, \
         patch.object(game.state, 'update') as mock_state_update:
        
        # Run the game
        result = game.run()
        
        # Verify expected behavior
        assert result == "success"
        
        # Verify all methods were called
        mock_tank_move.assert_called_once()
        mock_tank_fire.assert_called_once()
        mock_proj_move.assert_called_once()
        mock_proj_interact.assert_called_once()
        mock_collision_detect.assert_called_once()
        mock_state_update.assert_called()


def test_main_function_success():
    """Test that the main function runs successfully."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Setup mock to return a successful game
        mock_game_instance = mock_game_class.return_value
        mock_game_instance.run.return_value = "success"
        
        # Call main function
        result = sys.modules[__name__].main()
        
        # Verify result
        assert result == "success"
        mock_game_class.assert_called_once()


def test_main_function_error_handling():
    """Test that the main function handles exceptions correctly."""
    with patch('tank_battle_game.game.Game', side_effect=Exception("Test error")):
        # Call main function
        result = sys.modules[__name__].main()
        
        # Verify result
        assert result == "error"