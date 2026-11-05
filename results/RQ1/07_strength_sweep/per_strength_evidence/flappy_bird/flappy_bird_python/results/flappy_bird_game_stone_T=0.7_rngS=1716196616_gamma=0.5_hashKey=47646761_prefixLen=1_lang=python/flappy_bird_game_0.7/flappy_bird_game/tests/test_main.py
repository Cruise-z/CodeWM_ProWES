"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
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
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=34, height=24)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 34
    assert bird.height == 24
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=34, height=24)
    initial_velocity = bird.vy
    
    # Flap should increase velocity (negative because Y increases downward)
    bird.flap()
    assert bird.vy < initial_velocity


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=34, height=24)
    initial_velocity = bird.vy
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=34, height=24)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=300, width=34, height=24)
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 134
    assert bottom == 324


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=34, height=24)
    bird.vy = 5
    bird.alive = False
    bird.collided = True
    
    # Reset bird
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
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
    initial_x = pipe.x
    
    # Move pipe
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe rect: (x, 0, x+width, gap_y)
    assert upper_rect == (300, 0, 360, 200)
    
    # Lower pipe rect: (x, gap_y+gap_size, x+width, world_height)
    assert lower_rect == (300, 350, 360, 600)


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
    
    # Touching edges (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=34, height=24)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=34, height=24)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=34, height=24)
    assert bird_hits_boundary(bird, world_height=600) is False


def test_collision_bird_hits_pipe_upper():
    """Test bird collision with upper pipe segment."""
    bird = Bird(x=320, y=150, width=34, height=24)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Should hit upper pipe
    assert bird_hits_pipe(bird, pipe, world_height=600) is True


def test_collision_bird_hits_pipe_lower():
    """Test bird collision with lower pipe segment."""
    bird = Bird(x=320, y=400, width=34, height=24)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Should hit lower pipe
    assert bird_hits_pipe(bird, pipe, world_height=600) is True


def test_game_initialization():
    """Test Game initialization with default parameters."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    assert game.state == 'running'


def test_game_step_with_pipe_collision():
    """Test game step where bird collides with a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 150
    game.bird.y = 200
    
    # Step until collision
    for _ in range(10):
        game.step()
        if game.state != 'running':
            break
    
    # Game should be over due to collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 200  # Past the pipe's x position
    game.bird.y = 300  # Within the gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should increase
    assert game.score == 1


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_velocity = game.bird.vy
    
    # Flap
    game.flap()
    
    # Velocity should decrease (positive Y means falling)
    assert game.bird.vy < initial_velocity


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    game.bird.x = 200
    game.bird.y = 300
    game.step()  # This should score
    
    # Save initial state
    initial_score = game.score
    initial_bird_x = game.bird.x
    initial_bird_y = game.bird.y
    
    # Reset the game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    
    # Get state
    state = game.get_state()
    
    # Verify structure
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Verify bird data
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['bird']['alive'] is True
    
    # Verify pipes data
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 150
    assert state['pipes'][0]['width'] == 60
    assert state['pipes'][0]['gap_y'] == 200
    assert state['pipes'][0]['gap_size'] == 150
    
    # Verify other data
    assert state['score'] == 0
    assert state['state'] == 'running'