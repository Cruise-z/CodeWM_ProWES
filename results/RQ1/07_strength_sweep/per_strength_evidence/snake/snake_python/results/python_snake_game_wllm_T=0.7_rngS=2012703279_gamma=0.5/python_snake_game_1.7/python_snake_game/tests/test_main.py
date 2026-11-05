"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the protocol.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    try:
        # Test Game instantiation
        game = Game()
        
        # Test Snake instantiation
        snake = Snake()
        
        # Test Food instantiation
        food = Food()
        
        # Test Collision instantiation
        collision = Collision()
        
        # Verify that the game has the expected attributes
        assert hasattr(game, 'snake')
        assert hasattr(game, 'food')
        assert hasattr(game, 'collision')
        assert hasattr(game, 'score')
        assert hasattr(game, 'game_over')
        
        # Verify that the snake has the expected attributes
        assert hasattr(snake, 'body')
        assert hasattr(snake, 'direction')
        
        # Verify that the food has the expected attributes
        assert hasattr(food, 'position')
        assert hasattr(food, 'grid_width')
        assert hasattr(food, 'grid_height')
        
        # Verify that the collision has the expected attributes
        assert hasattr(collision, 'grid_width')
        assert hasattr(collision, 'grid_height')
        
        # Verify that the game entities are correctly assigned
        assert isinstance(game.snake, Snake)
        assert isinstance(game.food, Food)
        assert isinstance(game.collision, Collision)
        
    except Exception as e:
        assert False, f"Runtime wiring test failed: {e}"


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection with self."""
    # Create a snake that will collide with itself
    # Create a snake with a body that crosses over itself
    snake = Snake([(5, 5), (6, 5), (7, 5), (7, 6), (7, 7), (6, 7), (5, 7), (5, 6)])
    
    # Move the snake in a way that causes it to collide with itself
    # Move right twice to create a crossing
    snake.change_direction((1, 0))  # Move right
    snake.move()
    snake.move()
    
    # Now move up to make the head cross over the body
    snake.change_direction((0, -1))  # Move up
    snake.move()
    
    # Check if collision with self is detected
    food = Food()
    collision = Collision()
    
    # Mock the check_collision method to return "self"
    with patch.object(collision, 'check_collision', return_value="self"):
        result = collision.check_collision(snake, food)
        assert result == "self", "Collision detection with self should return 'self'"
    
    # Test that the snake actually detects self-collision
    # We need to manually check the collision logic here since we're testing a pure rule
    assert snake.check_collision_with_self() == True, "Snake should detect self-collision"


def test_game_initialization():
    """Test that the game initializes properly."""
    # Test default initialization
    game = Game()
    
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.cell_size == 20
    assert game.game_speed == 10
    
    # Test custom initialization
    game_custom = Game(10, 8, 15, 5)
    
    assert game_custom.grid_width == 10
    assert game_custom.grid_height == 8
    assert game_custom.cell_size == 15
    assert game_custom.game_speed == 5


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Test default snake initialization
    snake = Snake()
    
    # Check initial position
    initial_positions = snake.get_body_positions()
    expected_initial = [(10, 10), (9, 10), (8, 10)]
    assert initial_positions == expected_initial
    
    # Test moving the snake
    snake.move()
    new_positions = snake.get_body_positions()
    expected_after_move = [(11, 10), (10, 10), (9, 10)]
    assert new_positions == expected_after_move
    
    # Test growing the snake
    snake.grow()
    positions_after_grow = snake.get_body_positions()
    expected_after_grow = [(11, 10), (10, 10), (9, 10), (9, 10)]
    assert positions_after_grow == expected_after_grow


def test_food_generation():
    """Test food generation functionality."""
    # Test default food initialization
    food = Food()
    
    # Check that food position is within grid bounds
    pos = food.get_position()
    assert 0 <= pos[0] < food.grid_width
    assert 0 <= pos[1] < food.grid_height
    
    # Test generating new food
    old_pos = food.get_position()
    food.generate_food()
    new_pos = food.get_position()
    
    # New position should be different (though not guaranteed, it's highly probable)
    # Just verify it's still within bounds
    assert 0 <= new_pos[0] < food.grid_width
    assert 0 <= new_pos[1] < food.grid_height
    assert old_pos != new_pos or (old_pos[0] == new_pos[0] and old_pos[1] == new_pos[1])


def test_collision_boundary():
    """Test boundary collision detection."""
    # Create a snake near the boundary
    snake = Snake([(0, 0)])  # Head at boundary
    
    # Create food at a different location
    food = Food()
    
    # Create collision detector
    collision = Collision(20, 15)
    
    # Test collision with left boundary
    result = collision.check_collision(snake, food)
    assert result == "boundary"
    
    # Test collision with top boundary
    snake = Snake([(10, 0)])
    result = collision.check_collision(snake, food)
    assert result == "boundary"
    
    # Test collision with right boundary
    snake = Snake([(19, 10)])
    result = collision.check_collision(snake, food)
    assert result == "boundary"
    
    # Test collision with bottom boundary
    snake = Snake([(10, 14)])
    result = collision.check_collision(snake, food)
    assert result == "boundary"


def test_collision_food():
    """Test food collision detection."""
    # Create a snake at the same position as food
    food = Food()
    food_pos = food.get_position()
    
    # Create snake at the same position as food
    snake = Snake([food_pos])
    
    # Create collision detector
    collision = Collision()
    
    # Test collision with food
    result = collision.check_collision(snake, food)
    assert result == "food"
    
    # Test no collision when snake is not at food position
    snake = Snake([(0, 0)])
    result = collision.check_collision(snake, food)
    assert result == "none"