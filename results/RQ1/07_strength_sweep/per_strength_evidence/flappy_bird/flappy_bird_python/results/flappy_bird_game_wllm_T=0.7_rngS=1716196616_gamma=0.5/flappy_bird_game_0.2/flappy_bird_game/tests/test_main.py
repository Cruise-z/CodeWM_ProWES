"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game mechanics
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
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Apply flap
    bird.flap()
    
    # Should have upward velocity
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set initial velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.y == 302.0


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
    bird.reset(x=200, y=400)
    
    # Should restore initial state
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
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
    
    # Move pipe
    pipe.move(-2.0)
    
    assert pipe.x == 198.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 125  # gap_y - gap_size/2
    assert gap_bottom == 375  # gap_y + gap_size/2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe region
    assert upper_rect[0] == 200  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 250  # right
    assert upper_rect[3] == 125  # bottom (gap_top)
    
    # Lower pipe region
    assert lower_rect[0] == 200  # left
    assert lower_rect[1] == 375  # top (gap_bottom)
    assert lower_rect[2] == 250  # right
    assert lower_rect[3] == 600  # bottom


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
    
    # Touching edges
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False  # Not intersecting


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    # Bird collides with upper pipe
    bird = Bird(x=220, y=100, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=220, y=400, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through pipe gap
    bird = Bird(x=220, y=250, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    assert game.state == 'running'
    
    # Step the game
    game.step()
    
    # Should still be running
    assert game.state == 'running'


def test_game_flap():
    """Test game flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Get initial velocity
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy != initial_vy


def test_game_step_with_boundary_collision():
    """Test game step resulting in boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Move bird to top boundary
    game.bird.y = 0
    game.bird.vy = 0
    
    # Step until collision
    for _ in range(10):
        game.step()
        if game.state != 'running':
            break
    
    # Should be game over due to boundary collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_pipe_collision():
    """Test game step resulting in pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that will collide
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 220
    game.bird.y = 100
    game.bird.vy = 0
    
    # Step until collision
    for _ in range(10):
        game.step()
        if game.state != 'running':
            break
    
    # Should be game over due to pipe collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 240  # Past the pipe
    game.bird.y = 250  # In the gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.bird.x = 240
    game.bird.y = 250
    game.step()  # Trigger scoring
    
    # Verify state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset
    game.reset()
    
    # Should restore initial state
    assert game.score == 0
    assert game.pipes == []
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default bird position
    assert game.bird.y == 300  # Default bird position


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    state = game.get_state()
    
    expected_keys = {'world_width', 'world_height', 'gravity', 'pipe_speed',
                     'bird_x', 'bird_y', 'bird_vy', 'bird_alive', 'pipes',
                     'score', 'state', 'end_when_no_pipes'}
    
    assert set(state.keys()) == expected_keys
    assert state['world_width'] == 400
    assert state['world_height'] == 600
    assert state['gravity'] == 0.5
    assert state['pipe_speed'] == 2.0
    assert state['bird_x'] == 100
    assert state['bird_y'] == 300
    assert state['bird_vy'] == 0
    assert state['bird_alive'] is True
    assert state['pipes'] == []
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert state['end_when_no_pipes'] is False