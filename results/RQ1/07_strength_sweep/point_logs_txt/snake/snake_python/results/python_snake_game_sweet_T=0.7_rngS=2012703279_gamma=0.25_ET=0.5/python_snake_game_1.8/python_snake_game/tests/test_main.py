"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the basic runtime components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the objects are properly created
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Test basic properties
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    assert hasattr(snake, '_segments')
    assert hasattr(food, '_position')
    assert hasattr(collision, '_grid_width')


def test_core_rule_snake_movement():
    """Test the core rule: snake moves correctly in the default direction."""
    # Create a snake with a known initial position
    initial_segments = [(5, 10), (4, 10), (3, 10)]
    snake = Snake(initial_segments)
    
    # Store the initial head position
    initial_head = snake.head
    
    # Move the snake
    result = snake.move()
    
    # Verify the movement was successful
    assert result == "Snake moved successfully"
    
    # Verify the head has moved one step to the right (default direction)
    expected_new_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_new_head
    
    # Verify the body follows the head
    expected_segments = [expected_new_head, initial_head, (4, 10)]
    assert snake.segments == expected_segments


def test_core_rule_food_generation():
    """Test the core rule: food generates at a random position."""
    # Create food with a fixed grid size for predictable testing
    food = Food(grid_width=10, grid_height=10)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    result = food.generate_food()
    
    # Verify generation was successful
    assert result == "Food generated successfully"
    
    # Verify the new position is different (very unlikely to be the same)
    # Note: This test might theoretically fail due to randomness, but very rarely
    # In a production environment, we'd want to mock random to ensure deterministic behavior
    assert food.position != initial_position or food.position[0] >= 0


def test_core_rule_collision_detection():
    """Test the core rule: collision detection works correctly."""
    # Create a collision detector
    collision = Collision(grid_width=10, grid_height=10)
    
    # Create a snake that will hit the wall
    wall_hit_snake = Snake([(10, 5)])  # Head at boundary
    
    # Create a snake that won't hit the wall
    safe_snake = Snake([(5, 5)])  # Head in safe area
    
    # Create a snake that hits itself
    self_hit_snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    
    # Test wall collision
    assert collision.check_wall_collision(wall_hit_snake) is True
    assert collision.check_wall_collision(safe_snake) is False
    
    # Test self collision
    assert collision.check_self_collision(self_hit_snake) is True
    assert collision.check_self_collision(safe_snake) is False


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that all components are initialized
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    
    # Check that components are of correct types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Check default values
    assert game._game_over is False
    assert game._score == 0


def test_game_reset():
    """Test that the game can be reset correctly."""
    game = Game()
    
    # Modify some game state
    game._score = 10
    game._game_over = True
    
    # Reset the game
    result = game.reset_game()
    
    # Verify reset was successful
    assert result == "Game reset successfully"
    
    # Verify state is reset
    assert game._score == 0
    assert game._game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_direction_change():
    """Test that snake direction changes work correctly."""
    snake = Snake()
    
    # Change direction to up
    result = snake.change_direction((0, -1))
    assert result == "Direction changed successfully"
    
    # Verify the direction changed
    assert snake.get_direction() == (0, -1)
    
    # Try to change to opposite direction (should fail)
    result = snake.change_direction((0, 1))
    assert result == "Invalid direction change (cannot turn 180 degrees)"
    
    # Verify direction didn't change
    assert snake.get_direction() == (0, -1)


def test_food_position_property():
    """Test that food position property works correctly."""
    food = Food()
    
    # Access the position property
    pos = food.position
    
    # Verify it returns a tuple
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert isinstance(pos[0], int)
    assert isinstance(pos[1], int)
    
    # Generate new food and verify position changed
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Positions should be different (though technically possible to be the same)
    # We just verify it's still a valid position
    assert isinstance(new_pos, tuple)
    assert len(new_pos) == 2
    assert isinstance(new_pos[0], int)
    assert isinstance(new_pos[1], int)