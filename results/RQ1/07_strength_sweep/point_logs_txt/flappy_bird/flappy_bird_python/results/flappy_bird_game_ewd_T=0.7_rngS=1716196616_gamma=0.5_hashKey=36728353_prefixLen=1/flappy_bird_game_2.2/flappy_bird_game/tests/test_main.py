"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game
using pytest without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    # Velocity should change due to flap impulse
    assert bird.vy != initial_velocity
    # Bird should be alive after flapping
    assert bird.alive is True


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Velocity should increase (negative because Y axis points down)
    assert bird.vy > initial_velocity
    assert bird.vy == 0.5


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    # Update position with current velocity
    bird.update_position()
    
    # Position should change based on velocity
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity
    assert bird.vy == initial_velocity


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
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200.0
    assert gap_bottom == 350.0


def test_pipe_body_regions():
    """Test Pipe body region calculations."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region: from top to gap_top
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 350.0  # right
    assert upper_rect[3] == 200.0  # bottom
    
    # Lower pipe region: from gap_bottom to bottom
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 350.0  # top
    assert lower_rect[2] == 350.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_bird_boundary():
    """Test bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Test top boundary collision
    bird = Bird(x=100.0, y=-10.0, width=30, height=20)
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Test bottom boundary collision
    bird.y = 610.0
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Test no boundary collision
    bird.y = 300.0
    result = bird_hits_boundary(bird, 600)
    assert result is False


def test_collision_bird_pipe():
    """Test bird-pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=50, gap_y=200, gap_size=150)
    
    # Test collision with upper pipe
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is True
    
    # Move bird to safe area above gap
    bird.y = 150.0
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is False
    
    # Move bird to safe area below gap
    bird.y = 400.0
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is False


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Test intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Test non-intersecting rectangles
    rect1 = (0, 0, 5, 5)
    rect2 = (10, 10, 15, 15)
    assert rects_intersect(rect1, rect2) is False
    
    # Test touching edges
    rect1 = (0, 0, 5, 5)
    rect2 = (5, 0, 10, 5)
    assert rects_intersect(rect1, rect2) is True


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
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test stepping through game without pipes."""
    game = Game(400, 600, 0.5, 2.0)
    
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    
    # Step the game
    game.step()
    
    # State should remain running
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0
    # Bird should have moved due to gravity
    assert game.bird.y > 300.0


def test_game_step_with_pipe():
    """Test stepping through game with a pipe."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Let the bird fall and hit the pipe
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
    
    # Game should be over due to collision
    assert game.state == 'game_over'


def test_game_flap():
    """Test flap functionality."""
    game = Game(400, 600, 0.5, 2.0)
    
    initial_velocity = game.bird.vy
    game.flap()
    
    # Velocity should have changed
    assert game.bird.vy != initial_velocity
    # Bird should still be alive
    assert game.bird.alive is True


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 360.0
    game.bird.y = 300.0
    
    # Step to trigger scoring
    game.step()
    
    # Should have scored
    assert game.score == 1
    # Pipe should be marked as scored
    assert game.pipes[0].scored is True


def test_game_reset():
    """Test resetting the game."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Modify game state
    game.bird.x = 100.0
    game.score = 5
    game.state = 'game_over'
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    # Bird should be back at start
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no pipes are active."""
    game = Game(400, 600, 0.5, 2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and let it pass
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Step until pipe moves off screen
    for _ in range(200):
        game.step()
        if game.state != 'running':
            break
    
    # Game should be completed since no active pipes and end_when_no_pipes=True
    assert game.state == 'completed'