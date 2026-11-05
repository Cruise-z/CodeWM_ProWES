"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from unittest.mock import Mock, patch

# Import the modules that are part of the protocol
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Store initial position
    initial_pos = tank.get_position()
    
    # Move the tank
    tank.move()
    
    # Position should have changed
    new_pos = tank.get_position()
    assert new_pos != initial_pos
    
    # Verify the movement direction (0 degrees = right)
    expected_x = initial_pos[0] + 5.0  # speed = 5.0
    expected_y = initial_pos[1]  # no vertical movement at 0 degrees
    assert abs(new_pos[0] - expected_x) < 0.001
    assert abs(new_pos[1] - expected_y) < 0.001


def test_projectile_activation():
    """Test projectile activation and deactivation."""
    projectile = Projectile(position=(0.0, 0.0), direction=0.0)
    
    # Initially inactive
    assert not projectile.is_active()
    
    # Activate
    projectile.activate()
    assert projectile.is_active()
    
    # Deactivate
    projectile.deactivate()
    assert not projectile.is_active()


def test_collision_detection():
    """Test basic collision detection between tank and projectile."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.0, 0.0))
    projectile.activate()
    
    collision_detector = Collision()
    
    # Should detect collision when they're at the same position
    result = collision_detector.detect(tank, [projectile])
    assert result is not None
    assert len(result) == 2
    assert result[0] == 0  # tank index
    assert result[1] == 0  # projectile index


def test_state_management():
    """Test basic state management functionality."""
    state = State()
    
    # Check initial state
    assert state.get_game_status() == True
    assert state.get_scores() == {"player": 0, "enemy": 0}
    
    # Update scores
    state.add_score("player", 10)
    assert state.get_scores()["player"] == 10
    
    # Reset scores
    state.reset_scores()
    assert state.get_scores() == {"player": 0, "enemy": 0}


def test_game_run_method():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # Mock the components to avoid actual game logic
    with patch.object(game._tank, 'move') as mock_move, \
         patch.object(game._tank, 'fire') as mock_fire, \
         patch.object(game._projectile, 'move') as mock_projectile_move, \
         patch.object(game._projectile, 'interact') as mock_projectile_interact, \
         patch.object(game._collision, 'detect') as mock_detect, \
         patch.object(game._state, 'update') as mock_update:
        
        # Call run method - should execute without error
        # Note: The run method has a break statement to prevent infinite loop
        # in testing environment, so we just verify it doesn't crash
        try:
            game.run()
        except Exception as e:
            pytest.fail(f"Game run method failed with exception: {e}")
        
        # Verify that all methods were called
        mock_move.assert_called_once()
        mock_fire.assert_called_once()
        mock_projectile_move.assert_called_once()
        mock_projectile_interact.assert_called_once()
        mock_detect.assert_called_once()
        mock_update.assert_called_once()