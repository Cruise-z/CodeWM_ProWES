"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=5.0)
    
    # Verify position changed correctly
    assert tank.x == initial_x + 5.0 * 0.1
    assert tank.y == initial_y + 5.0 * 0.1


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=3.0)
    
    # Verify position changed correctly
    assert projectile.x == initial_x + 3.0 * 0.1
    assert projectile.y == initial_y + 3.0 * 0.1


def test_collision_detection():
    """Test basic collision detection between tank and projectile."""
    collision = Collision()
    
    # Test collision when objects are close enough
    result = collision.detect(
        tank_x=0.0, 
        tank_y=0.0, 
        projectile_x=0.8, 
        projectile_y=0.8, 
        tank_radius=1.0, 
        projectile_radius=0.5
    )
    assert result is True
    
    # Test no collision when objects are far apart
    result = collision.detect(
        tank_x=0.0, 
        tank_y=0.0, 
        projectile_x=2.0, 
        projectile_y=2.0, 
        tank_radius=1.0, 
        projectile_radius=0.5
    )
    assert result is False


def test_game_run_method():
    """Test that the game run method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the expected return value
    assert result == "Game cycle completed successfully"


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Verify initial state
    game_data = state.get_state()
    assert game_data['score'] == 0
    assert game_data['health'] == 100
    assert game_data['game_over'] is False
    assert game_data['round_number'] == 1
    
    # Update state with hit action
    state.update(action="hit")
    
    # Verify score and health updated
    assert state.get_score() == 10
    assert state.get_health() == 90
    
    # Update state with destroy action
    state.update(action="destroy")
    
    # Verify score updated
    assert state.get_score() == 60
    
    # Verify game is not over yet
    assert state.is_game_over() is False
    
    # Update state to make game over
    state.update(action="hit")  # This will reduce health to 80
    state.update(action="hit")  # This will reduce health to 70
    state.update(action="hit")  # This will reduce health to 60
    state.update(action="hit")  # This will reduce health to 50
    state.update(action="hit")  # This will reduce health to 40
    state.update(action="hit")  # This will reduce health to 30
    state.update(action="hit")  # This will reduce health to 20
    state.update(action="hit")  # This will reduce health to 10
    state.update(action="hit")  # This will reduce health to 0
    
    # Verify game is now over
    assert state.is_game_over() is True
    
    # Reset state
    state.reset()
    
    # Verify state was reset
    game_data = state.get_state()
    assert game_data['score'] == 0
    assert game_data['health'] == 100
    assert game_data['game_over'] is False
    assert game_data['round_number'] == 1