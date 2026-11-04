"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring that the protocol requirements
are met and the core functionality works as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """
    Test that the Game class can be initialized correctly.
    
    Verifies that all required components are properly set up
    and that the game state is initialized correctly.
    """
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600, segment_size=20, fps=10)
    
    # Verify game components were created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify game state initialization
    assert game.running is False
    assert game.score == 0
    
    # Verify grid dimensions calculation
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    
    # Verify snake initialization
    assert game.snake.head == (400, 300)  # Center of screen
    assert game.snake.direction == (1, 0)  # Starts moving right
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    Verifies that the snake can move in its current direction
    and that its segments update correctly.
    """
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify head moved in correct direction (right)
    expected_head = (120, 100)  # 100 + 1*20
    assert snake.head == expected_head
    
    # Verify body segments shifted
    assert len(snake.body) == 0  # No body segments initially
    
    # Clean up
    pygame.quit()


def test_snake_growth():
    """
    Test snake growth functionality.
    
    Verifies that the snake can grow when instructed to do so.
    """
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial segments count
    initial_segments = len(snake.get_all_segments())
    
    # Grow the snake
    snake.grow()
    
    # Verify snake grew
    assert len(snake.get_all_segments()) == initial_segments + 1
    
    # Verify new segment matches tail position
    tail = snake.get_all_segments()[-1]
    assert tail == (100, 100)  # Initial position
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """
    Test food generation functionality.
    
    Verifies that food can be generated and positioned correctly.
    """
    # Initialize pygame for testing
    pygame.init()
    
    # Create a food instance
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify initial position is set
    assert food.position is not None
    
    # Verify position is within valid grid range
    x, y = food.position
    assert 0 <= x < 800  # 40 * 20
    assert 0 <= y < 600  # 30 * 20
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    Verifies that collision checking works for different scenarios.
    """
    # Initialize pygame for testing
    pygame.init()
    
    # Create a collision detector
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test boundary collision
    head_position = (-10, 100)  # Outside left boundary
    segments = [(100, 100)]
    food_position = (200, 200)
    
    result = collision.check_collision(head_position, segments, food_position)
    assert result['boundary'] is True
    
    # Test self collision
    head_position = (100, 100)  # Same as first body segment
    segments = [(100, 100), (120, 100)]  # Head overlaps with first body segment
    food_position = (200, 200)
    
    result = collision.check_collision(head_position, segments, food_position)
    assert result['self'] is True
    
    # Test food collision
    head_position = (200, 200)  # Same as food position
    segments = [(100, 100)]
    food_position = (200, 200)
    
    result = collision.check_collision(head_position, segments, food_position)
    assert result['food'] is True
    
    # Test no collision
    head_position = (150, 150)
    segments = [(100, 100)]
    food_position = (200, 200)
    
    result = collision.check_collision(head_position, segments, food_position)
    assert result['boundary'] is False
    assert result['self'] is False
    assert result['food'] is False
    
    # Clean up
    pygame.quit()


def test_game_loop_integration():
    """
    Test integration of core components in a minimal game loop scenario.
    
    This simulates a basic game flow to ensure components work together.
    """
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600, segment_size=20, fps=1)
    
    # Verify game components can be accessed
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial state
    assert game.score == 0
    assert game.running is False
    
    # Verify snake starts at center
    expected_head = (400, 300)
    assert game.snake.head == expected_head
    
    # Verify food is placed somewhere
    assert game.food.get_position() is not None
    
    # Clean up
    pygame.quit()