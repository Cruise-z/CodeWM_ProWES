"""
Test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics,
collision detection, scoring, and state management.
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
    """Test Bird object initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap should apply negative velocity
    bird.flap()
    assert bird.vy < 0
    
    # Flap again should apply another impulse
    vy_before = bird.vy
    bird.flap()
    assert bird.vy < vy_before


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity multiple times
    g = 0.5
    bird.apply_gravity(g)
    assert bird.vy == g
    
    bird.apply_gravity(g)
    assert bird.vy == 2 * g


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Start with known velocity
    bird.vy = 5.0
    initial_y = bird.y
    
    bird.update_position()
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == 300 - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rectangle
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 125  # bottom (gap_y - gap_size/2)
    
    # Lower pipe rectangle
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 375  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert not rects_intersect(rect_a, rect_b)
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b)
    
    # Touching rectangles (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert not rects_intersect(rect_a, rect_b)


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Within boundaries - should not collide
    assert not bird_hits_boundary(bird, 600)
    
    # Below bottom boundary - should collide
    bird.y = 600
    assert bird_hits_boundary(bird, 600)
    
    # Above top boundary - should collide
    bird.y = -10
    assert bird_hits_boundary(bird, 600)


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Bird not near pipe - should not collide
    assert not bird_hits_pipe(bird, pipe, 600)
    
    # Bird colliding with upper pipe
    bird.x = 320
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, 600)
    
    # Bird colliding with lower pipe
    bird.y = 350
    assert bird_hits_pipe(bird, pipe, 600)
    
    # Bird in gap - should not collide
    bird.y = 200
    assert not bird_hits_pipe(bird, pipe, 600)


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Add initial bird position
    assert game.bird.x == 100
    assert game.bird.y == 300
    
    # Step forward
    game.step()
    
    # Bird should have fallen due to gravity
    assert game.bird.y > 300


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initially no vertical velocity
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Should have positive vertical velocity
    assert game.bird.vy < 0


def test_game_scoring():
    """Test pipe scoring logic."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 350  # Past pipe's x position
    
    # Step until collision check
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
    
    # Check score - should be 0 since we haven't passed the pipe yet
    assert game.score == 0
    
    # Move bird past pipe's right edge
    game.bird.x = 370
    
    # Step until collision check
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
    
    # Score should be incremented
    assert game.score == 1


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 320
    game.bird.y = 100  # Top pipe
    
    # Step to trigger collision check
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add some pipes and make the game go through steps
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Get initial state
    initial_bird_x = game.bird.x
    initial_bird_y = game.bird.y
    initial_score = game.score
    
    # Perform some steps
    game.flap()
    game.step()
    
    # Verify state changed
    assert game.bird.x != initial_bird_x
    assert game.bird.y != initial_bird_y
    assert game.score != initial_score
    
    # Reset game
    game.reset()
    
    # Verify state restored to initial values
    assert game.bird.x == initial_bird_x
    assert game.bird.y == initial_bird_y
    assert game.score == initial_score
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_game_completion():
    """Test game completion when no pipes remain and flag is set."""
    game = Game(
        world_width=400, 
        world_height=600, 
        gravity=0.5, 
        pipe_speed=3.0,
        end_when_no_pipes=True
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 370
    
    # Step until collision check
    for _ in range(50):
        game.step()
        if game.state != 'running':
            break
    
    # The game should be in completed state
    assert game.state == 'completed'


def test_game_get_state():
    """Test game state export."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    expected_keys = {'score', 'game_over', 'completed', 'bird', 'pipes'}
    assert set(state.keys()) >= expected_keys
    
    # Check bird properties
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    
    # Check pipes list
    assert isinstance(state['pipes'], list)