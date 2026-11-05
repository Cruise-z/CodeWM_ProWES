"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
to ensure the game components work together as expected.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_execution():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game loop executed successfully"


def test_tank_movement():
    """Test that the tank can move without errors."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    
    # This should not raise any exceptions
    tank.move()


def test_tank_firing():
    """Test that the tank can fire without errors."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    
    # This should not raise any exceptions
    tank.fire()


def test_projectile_movement():
    """Test that the projectile can move without errors."""
    projectile = Projectile(position=(5.0, 15.0), velocity=(1.0, 2.0))
    
    # This should not raise any exceptions
    projectile.move()


def test_projectile_interaction():
    """Test that the projectile can interact without errors."""
    projectile = Projectile(position=(5.0, 15.0), velocity=(1.0, 2.0))
    
    # This should not raise any exceptions
    projectile.interact()


def test_collision_detection():
    """Test that collision detection works correctly."""
    collision = Collision()
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(0.5, 0.5), velocity=(0.0, 0.0))
    
    # Test collision detection with a collision
    result = collision.detect(tank, [projectile])
    assert result is True
    
    # Test collision detection with no collision
    projectile_far = Projectile(position=(5.0, 5.0), velocity=(0.0, 0.0))
    result = collision.detect(tank, [projectile_far])
    assert result is False


def test_state_update():
    """Test that the game state can be updated."""
    state = State()
    
    # Update the state
    state.update()
    
    # Verify state was updated
    game_state = state.get_state()
    assert game_state['time'] == 1.0
    assert game_state['score'] == 10
    assert game_state['game_over'] is False


def test_state_reset():
    """Test that the game state can be reset."""
    state = State()
    
    # Modify the state
    state.update()
    state.update()
    
    # Reset the state
    state.reset()
    
    # Verify state was reset
    game_state = state.get_state()
    assert game_state['time'] == 0.0
    assert game_state['score'] == 0
    assert game_state['game_over'] is False