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
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Apply flap
    bird.flap()
    
    # Should have positive velocity (upward)
    assert bird.vy == bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase (negative because Y axis down)
    assert bird.vy == -gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.y == 300.0 + 5.0


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    
    # Reset
    bird.reset(x=200.0, y=400.0)
    
    # Should be reset to initial state
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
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
    
    # Move pipe
    dx = 5.0
    pipe.move(dx)
    
    # X should decrease by dx (moving left)
    assert pipe.x == 300.0 - dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    # Gap starts at gap_y, has size gap_size
    assert gap_top == 200.0
    assert gap_bottom == 200.0 + 150


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper rect: from top to gap_top
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 200.0  # bottom
    
    # Lower rect: from gap_bottom to bottom
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 350.0  # top
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    a = (0, 0, 10, 10)
    b = (15, 15, 25, 25)
    assert not bird_hits_boundary._rects_intersect(a, b)
    
    # Intersecting rectangles
    a = (0, 0, 10, 10)
    b = (5, 5, 15, 15)
    assert bird_hits_boundary._rects_intersect(a, b)
    
    # Touching edges
    a = (0, 0, 10, 10)
    b = (10, 0, 20, 10)
    assert bird_hits_boundary._rects_intersect(a, b)


def test_collision_bird_boundary():
    """Test bird boundary collision detection."""
    # Bird above world
    bird = Bird(x=100.0, y=-10.0, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below world
    bird = Bird(x=100.0, y=610.0, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird inside world
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_pipe():
    """Test bird-pipe collision detection."""
    # Bird collides with upper pipe
    bird = Bird(x=320.0, y=100.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=320.0, y=500.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap
    bird = Bird(x=320.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is False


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
    assert game.bird.x == 80.0
    assert game.bird.y == 300.0
    assert game.bird.alive is True
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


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


def test_game_step_without_pipes():
    """Test stepping when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.state == 'running'
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300.0
    assert game.state == 'running'


def test_game_step_with_pipe_collision():
    """Test game step with bird colliding with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Move bird into collision position
    game.bird.x = 100
    game.bird.y = 200
    
    # Step until collision
    while game.state == 'running':
        game.step()
    
    # Should be game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_boundary_collision():
    """Test game step with bird hitting boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird outside of world
    game.bird.y = -100
    
    # Step until collision
    while game.state == 'running':
        game.step()
    
    # Should be game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy != initial_vy


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 160  # Past pipe's right edge
    
    # Step until pipe is scored
    while game.score == 0:
        game.step()
    
    # Should score
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    game.bird.x = 160  # Past pipe's right edge
    
    # Advance to scoring
    while game.score == 0:
        game.step()
    
    # Store initial state
    initial_score = game.score
    initial_bird_x = game.bird.x
    initial_pipes_len = len(game.pipes)
    
    # Reset
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.bird.x == 80.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.state == 'running'


def test_game_get_state():
    """Test getting game state dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    state = game.get_state()
    
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Check bird details
    assert state['bird']['x'] == game.bird.x
    assert state['bird']['y'] == game.bird.y
    assert state['bird']['vy'] == game.bird.vy
    assert state['bird']['alive'] == game.bird.alive
    
    # Check pipes
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 100
    assert state['pipes'][0]['width'] == 60
    assert state['pipes'][0]['gap_y'] == 200
    assert state['pipes'][0]['gap_size'] == 150
    
    # Check other values
    assert state['score'] == 0
    assert state['state'] == 'running'