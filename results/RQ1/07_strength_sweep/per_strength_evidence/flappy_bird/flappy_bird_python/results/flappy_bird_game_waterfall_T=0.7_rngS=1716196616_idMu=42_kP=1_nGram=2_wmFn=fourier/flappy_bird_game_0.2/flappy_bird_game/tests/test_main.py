"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_velocity = bird.vy
    
    # Flap should change velocity
    bird.flap()
    assert bird.vy < initial_velocity
    
    # Flap again
    bird.flap()
    assert bird.vy < initial_velocity


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase (falling down)
    assert bird.vy > initial_velocity
    
    # Position should change accordingly
    assert bird.y > initial_y


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    
    # Position should change based on velocity
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset bird
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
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
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 125  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 375  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # One inside another
    rect1 = (0, 0, 20, 20)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hitting bottom
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hitting top
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Bird not colliding with pipe
    bird = Bird(x=100, y=300, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird colliding with upper pipe
    bird = Bird(x=320, y=100, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird colliding with lower pipe
    bird = Bird(x=320, y=500, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is True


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
    assert game.bird.x == 100
    assert game.bird.y == 300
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
    
    # Initial state
    assert game.state == 'running'
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    assert game.state == 'running'


def test_game_step_with_pipes():
    """Test game step with pipes present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    assert game.state == 'running'
    
    # Step the game
    game.step()
    
    # Pipe should have moved
    assert game.pipes[0].x < 300
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    
    # Game should still be running
    assert game.state == 'running'


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    initial_velocity = game.bird.vy
    
    # Flap
    game.flap()
    
    # Velocity should decrease (bird goes up)
    assert game.bird.vy < initial_velocity


def test_game_scoring():
    """Test game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 350  # Past the pipe's x position
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that bird will hit
    game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 160
    game.bird.y = 150  # Above gap
    
    # Step the game
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_boundary_collision():
    """Test game boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird at bottom boundary
    game.bird.y = 600
    
    # Step the game
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 350
    game.step()  # Trigger scoring
    
    # Change game state
    game.bird.y = 600  # Cause game over
    game.step()
    
    # Verify game is over
    assert game.state == 'game_over'
    assert game.score == 1
    
    # Reset game
    game.reset()
    
    # Game should be back to initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Get state
    state = game.get_state()
    
    # Check structure
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Check bird properties
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0.0
    assert state['bird']['alive'] is True
    
    # Check pipe properties
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 300
    assert state['pipes'][0]['width'] == 60
    assert state['pipes'][0]['gap_y'] == 200
    assert state['pipes'][0]['gap_size'] == 150
    assert state['pipes'][0]['active'] is True
    assert state['pipes'][0]['scored'] is False
    
    # Check other properties
    assert state['score'] == 0
    assert state['state'] == 'running'