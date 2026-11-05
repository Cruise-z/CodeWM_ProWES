"""Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works and validates one small core rule
of the game logic without relying on external dependencies.
"""

import sys
from unittest.mock import patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be instantiated successfully."""
    game = Game()
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be instantiated successfully."""
    tank = Tank()
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be instantiated successfully."""
    projectile = Projectile()
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be instantiated successfully."""
    collision = Collision()
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be instantiated successfully."""
    state = State()
    assert isinstance(state, State)


def test_game_run_success():
    """Test that the game runs successfully and returns 'success'."""
    game = Game()
    result = game.run()
    assert result == "success"


def test_tank_movement():
    """Test that tank movement updates position correctly."""
    tank = Tank()
    initial_x = tank._x
    initial_y = tank._y
    
    tank.move()
    
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that tank firing sets the correct state."""
    tank = Tank()
    assert tank._is_firing is False
    
    result = tank.fire()
    assert result is True
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that projectile movement updates position correctly."""
    projectile = Projectile()
    initial_x = projectile._x
    initial_y = projectile._y
    
    projectile.move()
    
    assert projectile._x == initial_x + 2.0
    assert projectile._y == initial_y + 2.0


def test_projectile_interaction():
    """Test that projectile interaction works correctly."""
    projectile = Projectile()
    projectile._is_active = True
    
    result = projectile.interact()
    assert result is True
    assert projectile._is_active is False


def test_collision_detection():
    """Test that collision detection returns expected value."""
    collision = Collision()
    result = collision.detect()
    assert result is None


def test_state_update():
    """Test that state updates work correctly."""
    state = State()
    initial_score = state._score
    
    state.update("hit_target")
    assert state._score == initial_score + 101  # 100 for hit_target + 1 default
    
    state.update("level_complete")
    assert state._score == initial_score + 202  # 200 for both events + 2 default
    
    state.update("game_over")
    assert state._score == initial_score + 303  # 300 for all events + 3 default


def test_main_function_success():
    """Test that the main function runs successfully."""
    with patch('sys.exit') as mock_exit:
        # Mock the exit to prevent actual termination
        mock_exit.return_value = None
        
        # Import main after mocking to avoid import side effects
        from Main import main
        
        result = main()
        assert result == "success"
        mock_exit.assert_called_once_with(0)


def test_main_function_error_handling():
    """Test that the main function handles exceptions correctly."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Setup exception to be raised during game creation
        mock_game_class.side_effect = Exception("Test exception")
        
        with patch('sys.exit') as mock_exit:
            # Mock the exit to prevent actual termination
            mock_exit.return_value = None
            
            # Import main after mocking to avoid import side effects
            from Main import main
            
            result = main()
            assert result == "error"
            mock_exit.assert_called_once_with(1)