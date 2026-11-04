"""
Protocol test for the tank battle game.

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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game running"


def test_tank_movement():
    """Test that Tank.move() executes without error."""
    tank = Tank()
    
    # This should not raise any exceptions
    tank.move()


def test_tank_firing():
    """Test that Tank.fire() executes without error."""
    tank = Tank()
    
    # This should not raise any exceptions
    tank.fire()


def test_projectile_movement():
    """Test that Projectile.move() executes without error."""
    projectile = Projectile()
    
    # This should not raise any exceptions
    projectile.move()


def test_projectile_interaction():
    """Test that Projectile.interact() executes without error."""
    projectile = Projectile()
    
    # This should not raise any exceptions
    projectile.interact()


def test_collision_detection():
    """Test that Collision.detect() executes without error."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile()
    
    # This should not raise any exceptions
    result = collision.detect(tank, [projectile])
    
    # Verify the return type
    assert isinstance(result, list)


def test_state_update():
    """Test that State.update() executes without error."""
    state = State()
    
    # This should not raise any exceptions
    state.update()


def test_state_get_state():
    """Test that State.get_state() returns the expected structure."""
    state = State()
    
    # This should not raise any exceptions
    game_state = state.get_state()
    
    # Verify the returned structure
    assert "game_status" in game_state
    assert "scores" in game_state
    assert "round_number" in game_state
    assert "game_time" in game_state
    assert isinstance(game_state["scores"], dict)


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running the full game flow."""
    # This test ensures that all modules can be imported and work together
    game = Game()
    
    # Run the game once
    result = game.run()
    
    # Verify that the game ran successfully
    assert result == "Game running"
    
    # Verify that the game state was updated
    state_dict = game._state.get_state()
    assert state_dict["game_time"] >= 1.0