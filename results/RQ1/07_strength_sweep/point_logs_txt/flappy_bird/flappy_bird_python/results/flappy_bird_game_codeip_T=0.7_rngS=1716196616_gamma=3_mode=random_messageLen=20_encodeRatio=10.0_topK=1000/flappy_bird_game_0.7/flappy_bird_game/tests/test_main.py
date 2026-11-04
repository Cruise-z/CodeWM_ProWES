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
    
    # Flap should apply positive impulse (upward velocity)
    assert bird.vy > initial_velocity
    assert bird.alive is True
    assert bird.collided is False


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    bird.vy = 5.0  # Start with upward velocity
    
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should decrease due to gravity
    assert bird.vy == 5.0 - gravity
    assert bird.alive is True
    assert bird.collided is False


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    bird.vy = 5.0
    
    initial_x, initial_y = bird.x, bird.y
    bird.update_position()
    
    # Position should change based on velocity
    assert bird.x == initial_x
    assert bird.y == initial_y + bird.vy
    assert bird.alive is True
    assert bird.collided is False


def test_bird_bounds():
    """Test Bird bounding box calculation."""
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
    """Test Pipe object initialization."""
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
    dx = 3.0
    
    pipe.move(dx)
    
    assert pipe.x == 300.0 - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200 - 150 / 2  # 125.0
    assert gap_bottom == 200 + 150 / 2  # 275.0


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (300.0, 0.0, 360.0, 125.0)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300.0, 275.0, 360.0, 600.0)
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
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
    # Bird within bounds
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hitting bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hitting top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    # Bird not colliding with pipe
    bird = Bird(x=100.0, y=100.0, width=30, height=20)
    pipe = Pipe(x=200.0, width=60, gap_y=300, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird colliding with upper pipe
    bird = Bird(x=220.0, y=100.0, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird colliding with lower pipe
    bird = Bird(x=220.0, y=500.0, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passing through gap (should not collide)
    bird = Bird(x=220.0, y=300.0, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game object initialization."""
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
    assert game.end_when_no_pipes is True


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


def test_game_step_without_collision():
    """Test game step with no collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert len(state['pipes']) == 1
    
    # Step the game
    game.step()
    
    # State should remain unchanged
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert len(state['pipes']) == 1
    assert game.pipes[0].x == 300 - game.pipe_speed


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    initial_velocity = game.bird.vy
    
    game.flap()
    
    # Velocity should have changed
    assert game.bird.vy > initial_velocity
    assert game.bird.alive is True


def test_game_collision_with_boundary():
    """Test game over when bird hits boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to bottom boundary
    game.bird.y = 600.0
    
    # Step the game
    game.step()
    
    # Should be game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test game over when bird hits pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 100
    game.bird.y = 200  # This should hit the upper pipe
    
    # Step the game
    game.step()
    
    # Should be game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 160  # Past the pipe's right edge
    
    # Step the game
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Modify game state
    game.score = 10
    game.bird.x = 200
    game.bird.y = 300
    game.state = 'game_over'
    
    # Reset the game
    game.reset()
    
    # All values should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add and remove a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    pipe.active = False  # Make inactive
    
    # Step the game
    game.step()
    
    # Should be completed
    assert game.state == 'completed'


def test_game_get_state():
    """Test game state serialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    state = game.get_state()
    
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Bird state
    bird_state = state['bird']
    assert bird_state['x'] == game.bird.x
    assert bird_state['y'] == game.bird.y
    assert bird_state['vy'] == game.bird.vy
    assert bird_state['alive'] == game.bird.alive
    
    # Pipe state
    pipe_state = state['pipes'][0]
    assert pipe_state['x'] == game.pipes[0].x
    assert pipe_state['width'] == game.pipes[0].width
    assert pipe_state['gap_y'] == game.pipes[0].gap_y
    assert pipe_state['gap_size'] == game.pipes[0].gap_size
    assert pipe_state['active'] == game.pipes[0].active
    assert pipe_state['scored'] == game.pipes[0].scored
    
    # Game state
    assert state['score'] == game.score
    assert state['state'] == game.state