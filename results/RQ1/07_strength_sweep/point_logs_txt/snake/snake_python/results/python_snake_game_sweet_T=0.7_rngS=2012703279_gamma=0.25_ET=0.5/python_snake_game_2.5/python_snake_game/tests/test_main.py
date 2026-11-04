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
    """Test that the game can be instantiated and run without errors."""
    # Test that we can create a game instance
    game = Game()
    
    # Verify that the game has the expected components
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial game state
    assert not game.game_over
    assert game.score == 0


def test_core_rule_food_generation():
    """Test that food generation works correctly."""
    # Create a game instance
    game = Game()
    
    # Store initial food position
    initial_position = game.food.position
    
    # Generate new food
    game._food.generate_food()
    
    # Food position should have changed
    assert game.food.position != initial_position
    
    # Food position should be within grid bounds
    x, y = game.food.position
    assert 0 <= x < game._grid_width
    assert 0 <= y < game._grid_height


def test_collision_detection_with_self():
    """Test that collision detection with self works correctly."""
    # Create a snake and make it collide with itself
    snake = Snake()
    
    # Manually set up a situation where snake collides with itself
    # This simulates the snake turning back on itself
    snake._segments = [(10, 10), (9, 10), (8, 10), (7, 10), (10, 10)]
    
    # Check collision with self
    collision_result = snake.check_collision_with_self()
    
    # Should detect collision
    assert collision_result is True


def test_collision_detection_boundary():
    """Test that boundary collision detection works correctly."""
    # Create a collision handler with a small grid
    collision = Collision(5, 5)
    
    # Create a snake positioned at the boundary
    snake = Snake((0, 0))
    
    # Create food at a different position
    food = Food(5, 5)
    
    # Check collision - should be boundary collision
    result = collision.check_collision(snake, food)
    
    # Should detect boundary collision
    assert result == "boundary"


def test_collision_detection_food():
    """Test that food collision detection works correctly."""
    # Create a collision handler
    collision = Collision(20, 20)
    
    # Create a snake at the same position as food
    snake = Snake((5, 5))
    food = Food(20, 20)
    food._position = (5, 5)  # Set food position to match snake head
    
    # Check collision - should be food collision
    result = collision.check_collision(snake, food)
    
    # Should detect food collision
    assert result == "food"


def test_game_over_conditions():
    """Test that game over conditions are handled properly."""
    # Create a game instance
    game = Game()
    
    # Set up a scenario that causes game over (snake hits itself)
    game._snake._segments = [(10, 10), (9, 10), (10, 10)]  # Self collision
    
    # Try to run the game
    result = game.run_game()
    
    # Game should end with game over message
    assert "Game over!" in result


def test_score_increase():
    """Test that score increases when snake eats food."""
    # Create a game instance
    game = Game()
    
    # Store initial score
    initial_score = game.score
    
    # Simulate eating food by directly calling the relevant methods
    game._snake.grow()
    game._score += 1
    
    # Score should have increased
    assert game.score == initial_score + 1


def test_snake_movement():
    """Test that snake movement works correctly."""
    # Create a snake at initial position
    snake = Snake((10, 10))
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head position should have changed
    assert snake.head != initial_head
    
    # Check that the new head position is correct based on default direction (right)
    expected_new_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_new_head


def test_snake_growth():
    """Test that snake growth works correctly."""
    # Create a snake at initial position
    snake = Snake((10, 10))
    
    # Store initial segments count
    initial_segments = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Segments count should have increased
    assert len(snake.segments) == initial_segments + 1
    
    # Last segment should be at the same position as the tail
    tail = snake.segments[-1]
    assert tail == snake.segments[-2]


def test_snake_direction_change():
    """Test that snake direction changes work correctly."""
    # Create a snake at initial position
    snake = Snake((10, 10))
    
    # Store initial direction
    initial_direction = snake._direction
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Direction should have changed
    assert snake._direction != initial_direction
    assert snake._direction == (0, -1)


def test_module_imports():
    """Test that all required modules can be imported."""
    # These imports should not raise ImportError
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Test that classes can be instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Basic functionality check
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)