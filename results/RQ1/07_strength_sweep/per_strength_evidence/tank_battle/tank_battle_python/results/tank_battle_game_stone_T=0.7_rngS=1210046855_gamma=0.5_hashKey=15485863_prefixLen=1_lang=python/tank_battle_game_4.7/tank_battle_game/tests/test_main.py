"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule
are working correctly according to the protocol requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(x=0.0, y=0.0)
    
    initial_x = tank.x
    initial_y = tank.y
    
    tank.move(distance=2.0)
    
    # Tank should have moved
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank(x=5.0, y=5.0, direction=45.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.x == 5.0
    assert projectile.y == 5.0
    assert projectile.direction == 45.0
    
    # Tank should not be able to fire again immediately
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=2.0)
    
    initial_x = projectile.x
    initial_y = projectile.y
    
    projectile.move()
    
    # Projectile should have moved
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_projectile_interaction():
    """Test that the Projectile class handles interactions."""
    projectile = Projectile(x=50.0, y=50.0, direction=0.0)
    
    # Projectile should be active initially
    assert projectile.active
    
    # Move projectile to boundary
    projectile.move(distance=100.0)
    
    # Projectile should be deactivated after boundary check
    assert not projectile.active


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0)
    
    collision = Collision()
    
    # Should detect collision since distance is less than collision radius
    assert collision.detect(tank, projectile)
    
    # Move projectile away
    projectile.x = 2.0
    projectile.y = 2.0
    
    # Should not detect collision now
    assert not collision.detect(tank, projectile)


def test_state_updates():
    """Test that the State class can update game state."""
    state = State()
    
    # Initial state
    assert state.score == 0
    assert state.round == 1
    assert not state.game_over
    assert state.winner is None
    
    # Create a tank and inactive projectile
    tank = Tank()
    projectile = Projectile(x=1.0, y=1.0)
    projectile.active = False
    
    # Update state
    state.update(tank, projectile)
    
    # Score should be updated
    assert state.score == 10
    assert state.round == 2
    assert not state.game_over


def test_game_run_integration():
    """Integration test for the main game loop."""
    game = Game()
    
    # Run one iteration of the game loop
    # Note: This doesn't actually run a full game loop, 
    # but tests that the components work together
    assert game.tank is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Test firing and moving
    if game.tank.can_fire():
        game.projectile = game.tank.fire()
    
    game.tank.move()
    
    # Projectile should be None or valid
    if game.projectile:
        game.projectile.move()
        game.projectile.interact()
        if game.projectile.active:
            collision_result = game.collision.detect(game.tank, game.projectile)
            # Collision handling would go here in a real implementation
        game.state.update(game.tank, game.projectile)
    else:
        game.state.update(game.tank, game.projectile)
    
    # Basic integration success - no exceptions thrown
    assert True