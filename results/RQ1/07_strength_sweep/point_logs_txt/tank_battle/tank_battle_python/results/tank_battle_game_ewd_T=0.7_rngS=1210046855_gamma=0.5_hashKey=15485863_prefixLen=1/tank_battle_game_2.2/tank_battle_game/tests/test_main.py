"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision, CollisionResult
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    initial_x = tank.x
    initial_y = tank.y
    
    tank.move(distance=1.0)
    
    # Tank should move 10% of distance in both x and y directions
    expected_x = initial_x + 1.0 * 0.1
    expected_y = initial_y + 1.0 * 0.1
    
    assert tank.x == expected_x
    assert tank.y == expected_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank(x=5.0, y=5.0, direction=45.0)
    
    projectile = tank.fire()
    
    assert isinstance(projectile, Projectile)
    assert projectile.x == 5.0
    assert projectile.y == 5.0
    assert projectile.direction == 45.0


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    initial_x = projectile.x
    initial_y = projectile.y
    
    projectile.move()
    
    # Projectile should move 10% of speed in both x and y directions
    expected_x = initial_x + projectile.speed * 0.1
    expected_y = initial_y + projectile.speed * 0.1
    
    assert projectile.x == expected_x
    assert projectile.y == expected_y


def test_collision_detection_no_collision():
    """Test that collision detection returns None when no collision occurs."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=2.0, y=2.0, direction=0.0)
    
    collision_detector = Collision()
    
    result = collision_detector.detect(tank, projectile)
    
    assert result is None


def test_collision_detection_with_collision():
    """Test that collision detection correctly identifies a collision."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0)
    
    collision_detector = Collision()
    
    result = collision_detector.detect(tank, projectile)
    
    assert result is not None
    assert result.collided is True
    assert result.object_type == "tank"
    assert result.impact_point_x == 0.0
    assert result.impact_point_y == 0.0


def test_state_update_with_projectile():
    """Test that the State class updates correctly when a projectile exists."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0)
    
    state = State()
    
    # Initial state
    assert state.score == 0
    assert state.round == 1
    assert state.game_over is False
    assert state.winner is None
    
    # Update state
    state.update(tank, projectile)
    
    # Score should increase
    assert state.score == 1
    
    # Round should remain the same
    assert state.round == 1
    
    # Game should not be over yet
    assert state.game_over is False
    assert state.winner is None


def test_state_update_round_progression():
    """Test that the State class progresses rounds correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0)
    
    state = State()
    
    # Simulate enough score to progress to next round
    state.score = 9
    
    # Update state multiple times to reach score threshold
    for _ in range(10):
        state.update(tank, projectile)
    
    # Should have progressed to round 2
    assert state.round == 2
    assert state.score == 0  # Score reset after round progression


def test_state_update_game_over():
    """Test that the State class correctly sets game over condition."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0)
    
    state = State()
    
    # Progress through rounds until game over
    for _ in range(5):
        state.update(tank, projectile)
    
    # Should be game over after 5 rounds
    assert state.game_over is True
    assert state.winner == "Player"