"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main game components can be imported and instantiated."""
    # Test that we can import and create instances of all core components
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic instantiation
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at origin
    snake = Snake(initial_position=(0, 0))
    
    # Test initial state
    assert snake.head == (0, 0)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction((1, 0))
    snake.move(bounds=(800, 600))
    
    # Should have moved one segment size to the right
    expected_head = (20, 0)
    assert snake.head == expected_head
    
    # Test growth
    snake.grow()
    snake.move(bounds=(800, 600))
    
    # Should have grown by one segment
    assert len(snake.segments) == 3  # original head + new head + old segment


def test_food_generation():
    """Test basic food generation functionality."""
    food = Food(segment_size=20)
    snake = Snake(initial_position=(0, 0))
    
    # Initially food should be marked as eaten
    assert food.is_eaten() == True
    
    # Generate food
    food.generate_food(bounds=(800, 600), snake_segments=snake.segments)
    
    # Food should now be positioned and not eaten
    assert food.is_eaten() == False
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Test self collision - snake with just head shouldn't collide
    snake = Snake(initial_position=(0, 0))
    assert Collision.check_self_collision(snake.segments) == False
    
    # Test self collision - snake with head overlapping body
    snake = Snake(initial_position=(0, 0))
    snake.grow()
    snake.move(bounds=(800, 600))
    # After moving, head should be at (20, 0) and body at (0, 0)
    # Now let's simulate a case where head would overlap body
    # We'll manually create a situation for testing
    segments_with_overlap = [(0, 0), (20, 0), (0, 0)]  # Head overlaps with body
    assert Collision.check_self_collision(segments_with_overlap) == True
    
    # Test boundary collision
    snake = Snake(initial_position=(-10, 0))  # Off left edge
    assert Collision.check_boundary_collision(snake.head, (800, 600), 20) == True
    
    snake = Snake(initial_position=(800, 0))  # Off right edge
    assert Collision.check_boundary_collision(snake.head, (800, 600), 20) == True
    
    # Test valid position (within bounds)
    snake = Snake(initial_position=(100, 100))
    assert Collision.check_boundary_collision(snake.head, (800, 600), 20) == False


def test_food_collision():
    """Test food collision detection."""
    snake = Snake(initial_position=(0, 0))
    food = Food(segment_size=20)
    food._position = (0, 0)  # Place food at snake head position
    
    # Test collision
    result = Collision.check_food_collision(snake.head, food.position, 20)
    assert result == True
    
    # Test no collision
    food._position = (20, 0)  # Place food elsewhere
    result = Collision.check_food_collision(snake.head, food.position, 20)
    assert result == False


def test_game_initialization():
    """Test that game initializes properly."""
    game = Game(window_width=800, window_height=600, segment_size=20)
    
    # Verify properties are set correctly
    assert game.window_width == 800
    assert game.window_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over == False
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.bounds == (800, 600)
    
    # Verify pygame is initialized (this is more of a integration test)
    try:
        pygame.display.get_driver()
        pygame_initialized = True
    except pygame.error:
        pygame_initialized = False
        
    # We don't assert on pygame initialization since it's system dependent
    # But we ensure we can create the object without errors
    assert game is not None


def test_snake_reset():
    """Test snake reset functionality."""
    snake = Snake(initial_position=(100, 100))
    snake.grow()
    snake.change_direction((0, 1))
    
    # Modify state
    original_segments = snake.segments[:]
    original_direction = snake._direction[:]
    
    # Reset snake
    snake.reset(initial_position=(50, 50))
    
    # Verify reset state
    assert snake.head == (50, 50)
    assert len(snake.segments) == 1
    assert snake._direction == (1, 0)  # Default direction
    assert snake._growth_pending == 0


def test_food_reset():
    """Test food reset functionality."""
    food = Food(segment_size=20)
    food._position = (100, 100)
    food._is_eaten = False
    
    # Reset food
    food.reset()
    
    # Verify reset state
    assert food.is_eaten() == True
    # Position might be different after reset, but it should be valid
    # Just verify it's not in an invalid state
    assert hasattr(food, '_position')