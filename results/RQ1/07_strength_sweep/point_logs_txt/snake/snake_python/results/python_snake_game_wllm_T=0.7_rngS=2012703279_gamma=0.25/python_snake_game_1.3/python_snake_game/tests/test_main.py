"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the main components can be imported and instantiated correctly.
    This verifies the basic runtime wiring of the application.
    """
    # Test that all required classes can be imported and instantiated
    try:
        # Test Game instantiation
        game = Game()
        
        # Test Snake instantiation
        snake = Snake()
        
        # Test Food instantiation
        food = Food(20, 15)
        
        # Test Collision instantiation
        collision = Collision(20, 15)
        
        # Verify that the components are properly initialized
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
        
        # Verify that the game components are properly linked
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        
        # Verify that the snake, food, and collision objects are correctly assigned
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
    except Exception as e:
        raise AssertionError(f"Runtime wiring test failed: {e}")


def test_core_rule_food_generation():
    """
    Test one small core rule: food generation.
    Verifies that food can be generated at random positions.
    """
    # Create a food instance
    food = Food(10, 10)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Verify that the position changed (or could change)
    # Note: There's a small probability of generating the same position
    # But we're testing that the method executes without error
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert all(isinstance(coord, int) for coord in food.position)
    
    # Verify that the position is within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_core_rule_snake_movement():
    """
    Test one small core rule: snake movement.
    Verifies that the snake moves correctly in a given direction.
    """
    # Create a snake with a known initial position
    initial_segments = [(5, 5), (4, 5), (3, 5)]  # Horizontal line
    snake = Snake(initial_segments)
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify that the head moved one step to the right (default direction)
    expected_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_head
    
    # Verify that the body follows (last segment is removed)
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection.
    Verifies that collisions between snake and food are detected correctly.
    """
    # Create a snake and food at the same position
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at same position as snake head
    
    # Create collision detector
    collision = Collision(10, 10)
    
    # Check collision
    collision_result = collision.check_collision(snake, food)
    
    # Verify that food collision is detected
    assert collision_result == "food"
    
    # Create a snake and food at different positions
    snake2 = Snake([(0, 0)])
    food2 = Food(10, 10)
    food2._position = (5, 5)  # Place food at different position
    
    # Check collision
    collision_result2 = collision.check_collision(snake2, food2)
    
    # Verify that no collision is detected
    assert collision_result2 == "none"


def test_game_initialization():
    """
    Test that the game initializes correctly with default parameters.
    """
    # Test default initialization
    game = Game()
    
    # Verify default grid size
    assert game._grid_width == 20
    assert game._grid_height == 15
    
    # Verify that components are initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify game state
    assert game._game_over is False
    assert game._score == 0


def test_game_over_condition():
    """
    Test that the game sets game_over flag correctly when collision occurs.
    """
    # Create a game instance
    game = Game()
    
    # Simulate a wall collision by moving snake outside the grid
    # Set snake to be at the edge
    game._snake = Snake([(0, 5)])  # Head at left edge
    
    # Manually trigger update to cause collision
    game._update_game_state()
    
    # Verify that game over flag is set
    assert game._game_over is True


def test_score_increase():
    """
    Test that the score increases when food is eaten.
    """
    # Create a game instance
    game = Game()
    
    # Set food position to match snake head
    game._snake = Snake([(5, 5)])
    game._food._position = (5, 5)
    
    # Store initial score
    initial_score = game._score
    
    # Manually trigger update to eat food
    game._update_game_state()
    
    # Verify that score increased
    assert game._score == initial_score + 1
    # Also verify that snake grew
    assert len(game._snake.segments) > 3  # Should have grown


def test_snake_growth():
    """
    Test that the snake grows when eating food.
    """
    # Create a snake with initial length
    initial_segments = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_segments)
    
    # Store initial length
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Verify that snake length increased
    assert len(snake.segments) == initial_length + 1
    
    # Verify that the new segment is at the tail position
    tail = snake.segments[-1]
    assert tail == initial_segments[-1]


def test_snake_direction_change():
    """
    Test that snake direction can be changed.
    """
    # Create a snake
    snake = Snake()
    
    # Store initial direction
    initial_direction = snake._direction
    
    # Change direction
    snake.change_direction((0, -1))  # Up
    
    # Verify that direction changed
    assert snake._direction != initial_direction
    assert snake._direction == (0, -1)
    
    # Try to change to opposite direction (should not work)
    snake.change_direction((0, 1))  # Down (opposite of up)
    
    # Direction should remain unchanged
    assert snake._direction == (0, -1)


def test_snake_self_collision():
    """
    Test that snake detects self-collision correctly.
    """
    # Create a snake that will collide with itself
    # This creates a scenario where head will be at same position as one of the body segments
    snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5)])
    
    # Move snake to make head overlap with body
    snake.change_direction((1, 0))  # Right
    snake.move()  # This should cause self-collision
    snake.move()  # Move again to ensure collision
    
    # Check for self-collision
    collision_detected = snake.check_self_collision()
    
    # Verify that self-collision was detected
    assert collision_detected is True


def test_food_eaten_check():
    """
    Test that food eaten check works correctly.
    """
    # Create food and snake
    food = Food(10, 10)
    snake = Snake([(5, 5)])
    
    # Position food at snake head
    food._position = (5, 5)
    
    # Check if food is eaten
    eaten = food.check_eaten(snake.head)
    
    # Verify that food was eaten
    assert eaten is True
    
    # Change food position
    food._position = (0, 0)
    
    # Check if food is eaten (should be false)
    eaten = food.check_eaten(snake.head)
    
    # Verify that food was not eaten
    assert eaten is False


def test_collision_with_wall():
    """
    Test that wall collision is detected.
    """
    # Create a collision detector
    collision = Collision(10, 10)
    
    # Create a snake near the wall
    snake = Snake([(-1, 5)])  # Head is outside left boundary
    
    # Create some food
    food = Food(10, 10)
    
    # Check collision
    result = collision.check_collision(snake, food)
    
    # Verify that wall collision was detected
    assert result == "wall"
    
    # Test another wall collision (top boundary)
    snake2 = Snake([(5, -1)])  # Head is outside top boundary
    result2 = collision.check_collision(snake2, food)
    
    # Verify that wall collision was detected
    assert result2 == "wall"
    
    # Test no collision case
    snake3 = Snake([(5, 5)])  # Head is inside bounds
    result3 = collision.check_collision(snake3, food)
    
    # Verify that no collision was detected
    assert result3 == "none"