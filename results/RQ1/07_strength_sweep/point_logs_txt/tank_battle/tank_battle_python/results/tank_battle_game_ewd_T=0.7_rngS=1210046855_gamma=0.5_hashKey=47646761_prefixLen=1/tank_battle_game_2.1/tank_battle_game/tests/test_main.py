"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    assert game is not None
    assert isinstance(game, Game)


def test_game_components_exist():
    """Test that all required components are properly initialized in the Game class."""
    game = Game()
    
    # Verify that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are instances of their respective classes
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(10.0, 10.0), direction=0.0)
    
    # Store initial position
    initial_x, initial_y = tank.get_position()
    
    # Move forward
    tank.move(forward=True)
    
    # Check that position has changed
    new_x, new_y = tank.get_position()
    assert new_x != initial_x or new_y != initial_y


def test_projectile_activation():
    """Test projectile activation and state management."""
    projectile = Projectile()
    
    # Initially, projectile should be inactive
    assert not projectile.is_active()
    
    # Activate projectile
    projectile.activate((5.0, 5.0), 90.0)
    
    # Check that projectile is now active
    assert projectile.is_active()
    
    # Check position
    assert projectile.get_position() == (5.0, 5.0)
    
    # Check direction
    assert projectile.get_direction() == 90.0


def test_collision_detection():
    """Test basic collision detection between tank and projectile."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(10.0, 0.0), direction=0.0)
    
    collision_detector = Collision()
    
    # Test collision when tank and projectile are close enough
    result = collision_detector.detect(tank, projectile)
    
    # Since distance is 10 units and threshold is 12 units, there should be a collision
    assert result is not None
    assert len(result) == 2
    
    # Verify collision point is calculated correctly (midpoint)
    expected_x = (0.0 + 10.0) / 2
    expected_y = (0.0 + 0.0) / 2
    assert result[0] == expected_x
    assert result[1] == expected_y


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Initial state should have default values
    game_data = state.get_state()
    assert game_data['score'] == 0
    assert game_data['health'] == 100
    assert game_data['level'] == 1
    assert game_data['game_over'] is False
    assert game_data['winner'] is None
    
    # Update state
    state.update()
    
    # Verify state was updated
    updated_data = state.get_state()
    assert updated_data == game_data
    
    # Test score manipulation
    state.add_score(100)
    assert state.get_score() == 100
    
    # Test health manipulation
    state.set_health(75)
    assert state.get_health() == 75
    
    # Test game over status
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Test winner manipulation
    state.set_winner("Player1")
    assert state.get_winner() == "Player1"


def test_runtime_wiring():
    """Test that all components can work together in a basic runtime scenario."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Initialize game with these components
    game = Game()
    
    # Verify that we can call methods on all components
    tank.move()
    tank.turn(45.0)
    fire_result = tank.fire()
    
    # If fire is on cooldown, it might return None
    if fire_result is not None:
        projectile.activate(fire_result[:2], fire_result[2])
        projectile.move()
        projectile.interact()
    
    # Test collision detection
    collision.detect(tank, projectile)
    
    # Update state
    state.update()
    
    # All operations should complete without exceptions
    assert True  # If we reach here, all operations succeeded