"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
to ensure the game components work together correctly.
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
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    result = game.run()
    assert result == "Game is running"


def test_tank_movement():
    """Test that Tank movement logic executes without errors."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    tank.move()
    # Since move() just prints, we verify it doesn't raise an exception


def test_tank_firing():
    """Test that Tank firing logic executes without errors."""
    tank = Tank()
    tank.fire()
    # Since fire() just prints, we verify it doesn't raise an exception


def test_projectile_movement():
    """Test that Projectile movement logic executes without errors."""
    projectile = Projectile(position=(5.0, 15.0), velocity=(1.0, 2.0))
    projectile.move()
    # Since move() just prints, we verify it doesn't raise an exception


def test_projectile_interaction():
    """Test that Projectile interaction logic executes without errors."""
    projectile = Projectile()
    projectile.interact()
    # Since interact() just prints, we verify it doesn't raise an exception


def test_collision_detection():
    """Test that Collision detection logic executes without errors."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update():
    """Test that State update logic executes without errors."""
    state = State()
    state.update()
    # Since update() just prints, we verify it doesn't raise an exception


def test_state_get_and_set():
    """Test that State get_state and set_state methods work correctly."""
    initial_state = {"score": 100, "health": 80}
    state = State(initial_state)
    
    # Test getting state
    retrieved_state = state.get_state()
    assert retrieved_state["score"] == 100
    assert retrieved_state["health"] == 80
    
    # Test setting state
    new_state = {"score": 150, "health": 90}
    state.set_state(new_state)
    
    updated_state = state.get_state()
    assert updated_state["score"] == 150
    assert updated_state["health"] == 90


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a game instance."""
    # This test ensures all modules can be imported and connected properly
    game = Game()
    
    # Verify all components are properly instantiated
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify the run method works
    result = game.run()
    assert result == "Game is running"