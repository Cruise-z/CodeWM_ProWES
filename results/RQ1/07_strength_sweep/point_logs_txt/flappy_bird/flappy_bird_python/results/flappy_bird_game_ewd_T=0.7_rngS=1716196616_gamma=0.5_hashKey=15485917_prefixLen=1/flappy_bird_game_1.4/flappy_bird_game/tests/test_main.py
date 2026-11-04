"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game mechanics.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)


def test_bird_initialization_and_physics():
    """Test Bird initialization and gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Test initial state
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.vy == 0.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    
    # Test gravity application
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == gravity  # Velocity should increase by gravity
    
    # Test position update
    bird.update_position()
    assert bird.y == 300.0 + gravity  # Y should increase by velocity
    
    # Test bounds calculation
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0
    
    # Test reset
    bird.reset(x=50.0, y=150.0)
    assert bird.x == 50.0
    assert bird.y == 150.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap_impulse():
    """Test Bird flap impulse effect."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Apply flap
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse
    
    # Update position after flap
    bird.update_position()
    assert bird.y == 300.0 - 8.0  # Should go up


def test_bird_boundary_collisions():
    """Test Bird boundary collision detection."""
    # Create a bird near the top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    
    # Test collision with top boundary
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Move bird inside bounds
    bird.y = 10.0
    assert bird_hits_boundary(bird, world_height=600) is False
    
    # Test collision with bottom boundary
    bird.y = 580.0  # Near bottom
    assert bird_hits_boundary(bird, world_height=600) is True


def test_pipe_initialization_and_movement():
    """Test Pipe initialization and movement."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    # Test initial state
    assert pipe.x == 300.0
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Test movement
    pipe.move(dx=-3.0)
    assert pipe.x == 297.0
    
    # Test gap bounds calculation
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325
    
    # Test body regions
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    assert upper_rect == (300.0, 0.0, 350.0, 175.0)  # (left, top, right, bottom)
    assert lower_rect == (300.0, 325.0, 350.0, 600.0)


def test_collision_detection():
    """Test collision detection functions."""
    # Test rectangle intersection
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    rect_c = (0, 0, 5, 5)
    rect_d = (6, 6, 10, 10)
    assert rects_intersect(rect_c, rect_d) is False
    
    # Test bird vs boundary collision
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    bird.y = 300.0
    assert bird_hits_boundary(bird, world_height=600) is False
    
    # Test bird vs pipe collision
    bird = Bird(x=320.0, y=200.0, width=30, height=20)  # Inside gap
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    # Should not collide since bird is in gap
    assert bird_hits_pipe(bird, pipe, world_height=600) is False
    
    # Move bird to hit upper pipe
    bird.y = 150.0
    assert bird_hits_pipe(bird, pipe, world_height=600) is True
    
    # Move bird to hit lower pipe
    bird.y = 350.0
    assert bird_hits_pipe(bird, pipe, world_height=600) is True


def test_game_initialization():
    """Test Game initialization and basic state."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Test initial state
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Verify pipe was added
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game stepping without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.state == 'running'
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300.0
    assert game.bird.vy > 0.0
    assert game.state == 'running'


def test_game_flap():
    """Test bird flapping."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0  # Default flap_impulse


def test_game_boundary_collision():
    """Test game over when bird hits boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to top boundary
    game.bird.y = 0.0
    
    # Step should detect collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Move bird to pass the pipe
    game.bird.x = 175  # Just past the pipe's x position
    
    # Step until pipe is scored
    while not pipe.scored:
        game.step()
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    game.bird.x = 175
    while not game.pipes[0].scored:
        game.step()
    
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset the game
    game.reset()
    
    # State should be reset
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_game_completion():
    """Test game completion when no active pipes and end_when_no_pipes is True."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Enable completion when no pipes
    game.end_when_no_pipes = True
    
    # Add a pipe
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Move bird past the pipe to score it
    game.bird.x = 175
    while not game.pipes[0].scored:
        game.step()
    
    # Now move the pipe off screen
    game.pipes[0].x = -100  # Move pipe off screen
    
    # Step until no active pipes
    while len(game.pipes) > 0:
        game.step()
    
    assert game.state == 'completed'