"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and instantiated correctly, and that basic game functionality works.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Verify snake attributes
    assert snake.segment_size == 20
    assert snake.head == initial_position
    assert snake.length == 1
    
    # Verify initial direction
    assert snake.direction == (1, 0)  # Right direction


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(40, 30, 20)
    
    # Verify food attributes
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    
    # Verify food position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision(40, 30, 20)
    
    # Verify collision attributes
    assert collision.segment_size == 20
    assert collision.grid_width == 40
    assert collision.grid_height == 30


def test_game_object_imports():
    """Test that all game objects can be imported correctly."""
    # These imports should not raise ImportError
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify they are the correct classes
    assert Game.__name__ == "Game"
    assert Snake.__name__ == "Snake"
    assert Food.__name__ == "Food"
    assert Collision.__name__ == "Collision"


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating and running a minimal game instance."""
    # This test ensures the basic structure works
    game = Game(screen_width=400, screen_height=300)
    
    # Verify we can access all components
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    
    # Verify the snake has been initialized properly
    assert game.snake.head == (200, 150)  # Center of 400x300 screen with 20px segments
    
    # Verify food and collision objects were created
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_core_rule_movement():
    """Test a small core rule: snake movement changes position."""
    # Create a snake at origin
    snake = Snake((0, 0), 20)
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that head position changed according to direction
    # Direction is initially (1, 0) - moving right
    expected_position = (20, 0)
    assert snake.head == expected_position
    
    # Move again
    snake.move()
    expected_position = (40, 0)
    assert snake.head == expected_position


def test_core_rule_direction_change():
    """Test a small core rule: snake direction can be changed."""
    snake = Snake((0, 0), 20)
    
    # Initial direction should be right
    assert snake.direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Change direction to down
    snake.change_direction((0, 1))
    assert snake.direction == (0, 1)
    
    # Try to reverse direction (should not work)
    snake.change_direction((1, 0))  # This should not change direction
    assert snake.direction == (0, 1)  # Direction should remain unchanged


def test_core_rule_food_generation():
    """Test a small core rule: food can be generated at random positions."""
    # Create food object
    food = Food(40, 30, 20)
    
    # Store initial position
    initial_position = food.get_position()
    
    # Generate new food
    food._generate_food()
    
    # Position should have changed
    assert food.get_position() != initial_position
    
    # Verify position is within bounds
    pos = food.get_position()
    assert 0 <= pos[0] < 40 * 20  # grid_width * segment_size
    assert 0 <= pos[1] < 30 * 20  # grid_height * segment_size


def test_core_rule_collision_detection():
    """Test a small core rule: collision detection works."""
    # Create collision detector
    collision = Collision(40, 30, 20)
    
    # Test boundary collision - head outside bounds
    assert collision.check_boundary_collision((-10, 100)) is True
    assert collision.check_boundary_collision((810, 100)) is True
    assert collision.check_boundary_collision((100, -10)) is True
    assert collision.check_boundary_collision((100, 610)) is True
    
    # Test boundary collision - head inside bounds
    assert collision.check_boundary_collision((100, 100)) is False
    
    # Test self collision - empty list
    assert collision.check_self_collision([]) is False
    
    # Test self collision - single segment
    assert collision.check_self_collision([(100, 100)]) is False
    
    # Test self collision - head collides with body
    segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with itself
    assert collision.check_self_collision(segments) is True
    
    # Test food collision
    assert collision.check_food_collision((100, 100), (100, 100)) is True
    assert collision.check_food_collision((100, 100), (120, 100)) is False


def test_game_restart():
    """Test that game can be restarted."""
    game = Game()
    
    # Modify game state
    game.score = 50
    game.game_over = True
    game.snake._segments = [(100, 100), (80, 100)]
    
    # Restart game
    game.restart_game()
    
    # Verify state reset
    assert game.score == 0
    assert game.game_over is False
    assert game.snake.length == 1
    assert game.snake.head == (200, 150)  # Center of screen