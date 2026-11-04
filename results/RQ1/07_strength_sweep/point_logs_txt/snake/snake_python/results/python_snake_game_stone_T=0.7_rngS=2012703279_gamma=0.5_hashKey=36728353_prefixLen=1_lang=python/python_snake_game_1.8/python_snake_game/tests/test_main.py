"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated correctly."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic instantiation
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify that the game contains the expected components
    assert isinstance(game.get_snake(), Snake)
    assert isinstance(game.get_food(), Food)
    assert isinstance(game.get_collision(), Collision)


def test_core_rule_collision_detection():
    """Test a small core rule: collision detection between snake and food."""
    # Create a game instance
    game = Game()
    
    # Get the snake and food from the game
    snake = game.get_snake()
    food = game.get_food()
    collision = game.get_collision()
    
    # Initially, snake should not collide with food (different positions)
    assert not collision.check_collision(snake, food)
    
    # Move snake to food position
    # First, let's manually set the snake head to match food position
    food_pos = food.get_position()
    snake_body = snake.get_body()
    
    # Modify snake body to have head at food position
    snake._body = [food_pos] + snake_body[1:]
    
    # Now they should collide
    assert collision.check_collision(snake, food)
    
    # Reset snake body
    snake._body = snake_body
    
    # Test wall collision detection
    # Create a snake positioned at the boundary
    snake_at_boundary = Snake((0, 0))
    snake_at_boundary.change_direction((-10, 0))  # Moving left
    snake_at_boundary.move()  # Move into wall
    
    assert collision.check_wall_collision(snake_at_boundary)
    
    # Test self collision
    # Create a snake that will collide with itself
    self_colliding_snake = Snake((100, 100))
    self_colliding_snake.change_direction((10, 0))
    self_colliding_snake.move()  # Move to create a body segment
    self_colliding_snake.change_direction((-10, 0))
    self_colliding_snake.move()  # Move back to collide with body
    
    # We expect the collision system to detect this
    assert collision.check_self_collision(self_colliding_snake)


def test_game_over_conditions():
    """Test that game over conditions are properly handled."""
    game = Game()
    
    # Initially game should not be over
    assert not game.is_game_over()
    
    # Test wall collision causes game over
    # Create a snake positioned at the boundary
    snake = game.get_snake()
    collision = game.get_collision()
    
    # Position snake at wall
    snake._body = [(0, 0)]  # Head at boundary
    snake.change_direction((-10, 0))  # Moving left
    snake.move()  # Move into wall
    
    # Update game state to trigger collision checks
    game._update_game_state()
    
    # Game should be over due to wall collision
    assert game.is_game_over()


def test_headless_friendly_api():
    """Test that the API is headless-friendly by testing pure logic modules."""
    # Test Snake module
    snake = Snake((100, 100))
    original_body = snake.get_body()
    
    # Test movement
    snake.move()
    new_body = snake.get_body()
    assert len(new_body) == len(original_body)
    
    # Test growth
    snake.grow()
    grown_body = snake.get_body()
    assert len(grown_body) == len(new_body) + 1
    
    # Test Food module
    food = Food((20, 20))
    food_pos = food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    
    # Test Collision module
    collision = Collision((20, 20))
    assert isinstance(collision, Collision)
    
    # Test that we can create a game without GUI dependencies
    game = Game()
    assert isinstance(game, Game)
    assert not game.is_game_over()
    

if __name__ == "__main__":
    # Run tests if executed directly
    test_runtime_wiring()
    test_core_rule_collision_detection()
    test_game_over_conditions()
    test_headless_friendly_api()
    print("All tests passed!")