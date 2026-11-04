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
    """Test that tank movement updates position correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position was updated
    assert tank.x == initial_x + 1.0
    assert tank.y == initial_y + 1.0


def test_projectile_movement():
    """Test that projectile movement updates position when active."""
    projectile = Projectile()
    
    # Initially inactive
    assert not projectile.active
    
    # Try to move inactive projectile
    initial_x = projectile.x
    initial_y = projectile.y
    projectile.move()
    
    # Position should remain unchanged
    assert projectile.x == initial_x
    assert projectile.y == initial_y
    
    # Activate projectile
    projectile.active = True
    
    # Move active projectile
    projectile.move()
    
    # Position should be updated
    assert projectile.x == initial_x + 2.0
    assert projectile.y == initial_y + 2.0


def test_collision_detection():
    """Test collision detection between tank and projectile."""
    collision = Collision()
    
    # Test collision when objects are close
    tank_pos = (0.0, 0.0)
    projectile_pos = (0.5, 0.5)
    assert collision.detect(tank_pos, projectile_pos) is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    projectile_pos = (2.0, 2.0)
    assert collision.detect(tank_pos, projectile_pos) is False


def test_game_state_management():
    """Test game state updates and retrieval."""
    state = State()
    
    # Check initial state
    assert state.get_current_state() == "idle"
    assert state.is_game_over() is False
    
    # Update to running state
    state.update("running")
    assert state.get_current_state() == "running"
    assert state.is_game_over() is False
    
    # Update to game over state
    state.update("game_over")
    assert state.get_current_state() == "game_over"
    assert state.is_game_over() is True


def test_game_run_method():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # The method should return "success" string
    assert result == "success"


def test_main_function_runtime_wiring():
    """Test that the main function properly initializes and runs the game."""
    with patch('sys.exit') as mock_exit:
        # Mock the Game.run() method to return success
        with patch.object(Game, 'run', return_value="success"):
            # Import main after patches to ensure they take effect
            from Main import main
            
            # Call main function
            result = main()
            
            # Verify result
            assert result == "success"
            
            # Verify sys.exit was called with correct exit code
            mock_exit.assert_called_once_with(0)