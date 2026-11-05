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
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    # Flap should give a positive upward velocity
    assert bird.vy > initial_velocity
    assert bird.alive is True


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    
    bird.apply_gravity(gravity)
    
    # Velocity should decrease (falling downward)
    assert bird.vy < initial_velocity
    assert bird.vy == initial_velocity - gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    bird.vy = 5.0
    
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.x == initial_x
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    dx = 3.0
    
    pipe.move(dx)
    
    assert pipe.x == 300.0 - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (300.0, 0.0, 360.0, 175.0)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300.0, 425.0, 360.0, 600.0)
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching rectangles (edge case)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False  # Not considered intersecting


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=60, gap_y=250, gap_size=150)
    
    # Bird collides with upper pipe
    bird.y = 150.0
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird.y = 450.0
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap
    bird.y = 250.0
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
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
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    state = game.get_state()
    assert state['state'] == 'running'
    
    # Step forward
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300.0
    assert game.bird.vy < 0.0
    
    # Game should still be running
    state = game.get_state()
    assert state['state'] == 'running'


def test_game_step_with_pipe_collision():
    """Test game step with pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    pipe = game.add_pipe(x=150, width=60, gap_y=300, gap_size=150)
    
    # Move bird into collision position
    game.bird.x = 150
    game.bird.y = 250  # Will hit upper pipe
    game.bird.vy = 0.0
    
    # Step until collision occurs
    while game.state == 'running':
        game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test game scoring when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=60, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 250  # Past the pipe's right edge
    game.bird.y = 300  # In the gap
    
    # Step multiple times to ensure scoring
    for _ in range(10):
        game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_velocity = game.bird.vy
    
    game.flap()
    
    # Bird should have a positive velocity after flapping
    assert game.bird.vy > initial_velocity


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and make some moves
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.flap()
    game.step()
    
    # Change state to game over
    game.bird.collided = True
    game.state = 'game_over'
    
    # Reset the game
    game.reset()
    
    # State should be reset
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Check bird state
    bird_state = state['bird']
    assert bird_state['x'] == 100.0
    assert bird_state['y'] == 300.0
    assert bird_state['vy'] == 0.0
    assert bird_state['alive'] is True
    assert bird_state['collided'] is False
    
    # Check other state values
    assert state['score'] == 0
    assert state['state'] == 'running'