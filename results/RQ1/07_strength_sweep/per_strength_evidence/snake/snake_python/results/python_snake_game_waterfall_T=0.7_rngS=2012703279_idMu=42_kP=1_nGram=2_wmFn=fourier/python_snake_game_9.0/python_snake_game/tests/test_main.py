"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
by testing the fundamental game components without requiring a graphical interface.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game(grid_width=10, grid_height=10, cell_size=20)
    
    assert game.game_over == False
    assert game.score == 0
    assert game._grid_width == 10
    assert game._grid_height == 10
    assert game._cell_size == 20


def test_snake_initialization():
    """Test that the Snake object initializes correctly."""
    snake = Snake(initial_position=(5, 5))
    
    assert snake.head == (5, 5)
    assert snake.direction == (1, 0)  # Default direction is right
    assert len(snake.segments) == 1


def test_food_initialization():
    """Test that the Food object initializes correctly."""
    food = Food(grid_width=10, grid_height=10)
    
    # Food position should be within grid bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_snake_movement():
    """Test that the Snake moves correctly."""
    snake = Snake(initial_position=(5, 5))
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that head moved one step in current direction (right)
    expected_head = (6, 5)  # (5+1, 5+0)
    assert snake.head == expected_head
    
    # Check that segments were updated properly
    assert len(snake.segments) == 1


def test_snake_growing():
    """Test that the Snake grows when instructed."""
    snake = Snake(initial_position=(5, 5))
    
    # Store initial segments
    initial_segments = snake.segments[:]
    
    # Grow the snake
    snake.grow()
    
    # Check that a new segment was added
    assert len(snake.segments) == 2
    assert snake.segments[-1] == initial_segments[-1]  # Tail should remain at same position


def test_food_generation():
    """Test that Food generates new positions."""
    food = Food(grid_width=10, grid_height=10)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (very likely, though theoretically possible to be same)
    # Just verify it's still within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_collision_with_food():
    """Test that collision detection works with food."""
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    
    # Set food position to match snake head
    food._position = (5, 5)
    
    # Check collision
    result = Collision.check_collision_with_food(snake, food)
    assert result is True


def test_collision_with_self():
    """Test that collision detection works with snake's own body."""
    snake = Snake(initial_position=(5, 5))
    
    # Add a segment that will cause collision when snake moves
    snake._segments.append((5, 6))
    snake._direction = (0, -1)  # Move upwards
    snake.move()  # Move to position (5, 6) which will collide with second segment
    
    # Check collision - should now be true because head and second segment are same
    result = Collision.check_collision_with_self(snake)
    assert result is True


def test_collision_with_walls():
    """Test that collision detection works with grid walls."""
    snake = Snake(initial_position=(0, 5))
    snake._direction = (-1, 0)  # Move left
    
    # Check collision with left wall (negative x)
    result = Collision.check_collision_with_walls(snake, 10, 10)
    assert result is True
    
    # Reset snake position
    snake = Snake(initial_position=(9, 5))
    snake._direction = (1, 0)  # Move right
    
    # Check collision with right wall (beyond grid width)
    result = Collision.check_collision_with_walls(snake, 10, 10)
    assert result is True
    
    # Reset snake position
    snake = Snake(initial_position=(5, 0))
    snake._direction = (0, -1)  # Move up
    
    # Check collision with top wall (negative y)
    result = Collision.check_collision_with_walls(snake, 10, 10)
    assert result is True
    
    # Reset snake position
    snake = Snake(initial_position=(5, 9))
    snake._direction = (0, 1)  # Move down
    
    # Check collision with bottom wall (beyond grid height)
    result = Collision.check_collision_with_walls(snake, 10, 10)
    assert result is True


def test_basic_runtime_wiring():
    """Test basic wiring by creating and running game components."""
    # Ensure all classes can be instantiated without error
    game = Game()
    snake = Snake()
    food = Food(10, 10)
    collision = Collision()
    
    # Verify all instances were created
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify basic properties work
    assert game.game_over == False
    assert snake.head == (10, 10)  # Default position
    assert food.position is not None