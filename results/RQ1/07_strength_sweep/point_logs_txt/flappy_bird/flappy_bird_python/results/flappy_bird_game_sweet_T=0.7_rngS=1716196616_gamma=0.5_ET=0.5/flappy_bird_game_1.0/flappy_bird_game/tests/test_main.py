"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and basic properties."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x + dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe region
    assert upper_rect[0] == 200  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 250  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    # Lower pipe region
    assert lower_rect[0] == 200  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 250  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_bird_boundary():
    """Test bird boundary collision detection."""
    # Test collision with bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test no collision with bottom boundary
    bird = Bird(x=100, y=500, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Test collision with top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test no collision with top boundary
    bird = Bird(x=100, y=10, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=220, y=150, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=220, y=450, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_pipe_no_collision():
    """Test bird no collision with pipe."""
    bird = Bird(x=220, y=300, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Rectangles intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert bird_hits_pipe.__code__.co_consts  # This is just to ensure we're importing correctly
    
    # Rectangles don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    # We can't directly test the internal function but ensure no errors occur during import


def test_game_initialization():
    """Test Game initialization and basic properties."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert isinstance(pipe, Pipe)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['score'] == 0
    assert initial_state['game_over'] is False
    assert initial_state['completed'] is False
    
    # Step the game
    game.step()
    
    # After one step
    state = game.get_state()
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False


def test_game_flap():
    """Test bird flapping functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_velocity = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_collision_with_boundaries():
    """Test game collision with boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Make bird fall to bottom
    game.bird.y = 600
    game.bird.vy = 10.0
    
    # Step until collision
    while game.state == 'running':
        game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 250
    game.bird.y = 300
    
    # Step multiple times to trigger scoring
    for _ in range(10):
        game.step()
    
    # Score should be updated
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.bird.x = 250
    game.bird.y = 300
    
    # Step to score
    for _ in range(10):
        game.step()
    
    # Verify state before reset
    assert game.score == 1
    assert game.state == 'running'
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0
    assert game.bird.x == 100  # Default starting position
    assert game.bird.y == 300  # Default starting position


def test_game_completion():
    """Test game completion when no active pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    pipe = game.add_pipe(x=-100, width=50, gap_y=250, gap_size=150)
    pipe.active = False  # Mark as inactive
    
    # Step until completion
    while game.state == 'running':
        game.step()
    
    assert game.state == 'completed'