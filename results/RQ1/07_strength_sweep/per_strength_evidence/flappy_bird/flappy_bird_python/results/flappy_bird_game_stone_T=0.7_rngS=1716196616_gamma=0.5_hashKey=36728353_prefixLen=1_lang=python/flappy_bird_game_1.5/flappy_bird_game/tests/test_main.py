"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Flap should apply positive impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse
    
    # Second flap should stack
    bird.flap()
    assert bird.vy == -16.0


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial position
    assert bird.x == 100.0
    assert bird.y == 300.0
    
    # Update with positive velocity
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == 305.0
    
    # Update with negative velocity
    bird.vy = -3.0
    bird.update_position()
    assert bird.y == 302.0


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=200.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 200.0
    assert right == 130.0
    assert bottom == 230.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Modify bird state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    # Move pipe left by 3 units
    pipe.move(-3.0)
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200.0
    assert gap_bottom == 350.0  # gap_y + gap_size


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rect: (x, 0, width, gap_y)
    assert upper_rect == (300.0, 0, 60, 200.0)
    
    # Lower pipe rect: (x, gap_y + gap_size, width, world_height)
    assert lower_rect == (300.0, 350.0, 60, 250.0)


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    a = (0, 0, 10, 10)
    b = (15, 15, 10, 10)
    assert rects_intersect(a, b) is False
    
    # Intersecting rectangles
    a = (0, 0, 10, 10)
    b = (5, 5, 10, 10)
    assert rects_intersect(a, b) is True
    
    # Touching edges (should not intersect)
    a = (0, 0, 10, 10)
    b = (10, 0, 10, 10)
    assert rects_intersect(a, b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=50.0, width=30, height=30)
    world_height = 600
    
    # Bird above top boundary
    assert bird_hits_boundary(bird, world_height) is True
    
    # Bird below bottom boundary
    bird.y = 580.0
    assert bird_hits_boundary(bird, world_height) is True
    
    # Bird within boundaries
    bird.y = 300.0
    assert bird_hits_boundary(bird, world_height) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=90.0, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    # Bird collides with upper pipe
    bird.x = 100.0
    bird.y = 180.0
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird collides with lower pipe
    bird.y = 370.0
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird passes through gap
    bird.y = 300.0
    assert bird_hits_pipe(bird, pipe, world_height) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0  # Default bird position
    assert game.bird.y == 300.0


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test game step without collisions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300.0
    assert game.bird.vy > 0.0
    assert game.state == 'running'
    assert game.score == 0


def test_game_flap():
    """Test flap functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0


def test_game_bird_boundary_collision():
    """Test game detects bird boundary collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Position bird above top boundary
    game.bird.y = -10.0
    
    # Step the game
    game.step()
    
    # Should detect collision and set game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_bird_pipe_collision():
    """Test game detects bird-pipe collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe that bird will hit
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 120.0
    game.bird.y = 200.0
    
    # Step the game
    game.step()
    
    # Should detect collision and set game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 150.0  # Beyond pipe x
    game.bird.y = 300.0
    
    # Step the game
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe and score
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    game.bird.x = 150.0
    game.step()
    
    # Verify state before reset
    assert game.score == 1
    assert game.state == 'running'
    assert len(game.pipes) == 1
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Get state
    state = game.get_state()
    
    # Verify state structure
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Verify bird properties
    bird_state = state['bird']
    assert bird_state['x'] == 100.0
    assert bird_state['y'] == 300.0
    assert bird_state['vy'] == 0.0
    assert bird_state['alive'] is True
    
    # Verify pipe properties
    pipe_state = state['pipes'][0]
    assert pipe_state['x'] == 100
    assert pipe_state['width'] == 60
    assert pipe_state['gap_y'] == 200
    assert pipe_state['gap_size'] == 150
    assert pipe_state['active'] is True
    assert pipe_state['scored'] is False
    
    # Verify other properties
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_game_completion_when_no_pipes():
    """Test game completion when no active pipes and end_when_no_pipes=True."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Set end condition
    game.end_when_no_pipes = True
    
    # Add and remove a pipe to make it inactive
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    pipe.active = False
    
    # Step the game
    game.step()
    
    # Should be completed since no active pipes and end_when_no_pipes=True
    assert game.state == 'completed'